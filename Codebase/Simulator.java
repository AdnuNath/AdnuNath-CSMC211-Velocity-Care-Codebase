import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

public class Simulator {
    private static Scanner sc = new Scanner(System.in);

    public static void run(SimulationData data) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n[Velocity Care Simulator]");
            System.out.println("1. Check Data");
            System.out.println("2. Supervisor Actions");
            System.out.println("3. Employee Actions");
            System.out.println("4. Attendance (mark absent / present)");
            System.out.println("0. Exit");
            choice = readInt("Choose: ");
            if (choice == 1) checkData(data);
            else if (choice == 2) supervisorActions(data);
            else if (choice == 3) employeeActions(data);
            else if (choice == 4) attendance(data);
            else if (choice != 0) System.out.println("Invalid choice.");
        }
        System.out.println("Goodbye.");
    }

    // ---------------------------------------------------------------- 1. CHECK DATA

    private static void checkData(SimulationData data) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Check Data ---");
            System.out.println("1. Cluster");
            System.out.println("2. Show Building");
            System.out.println("3. Show Supervisor");
            System.out.println("4. Show Staff");
            System.out.println("0. Back");
            choice = readInt("Choose: ");
            if (choice == 1) showClusters(data);
            else if (choice == 2) showBuildings(data);
            else if (choice == 3) showSupervisors(data);
            else if (choice == 4) showStaff(data);
            else if (choice != 0) System.out.println("Invalid choice.");
        }
    }

    private static void showClusters(SimulationData data) {
        for (Cluster cluster : data.getClusters()) {
            System.out.println("\n" + cluster.getName());
            printPlaces(cluster, "  ");
        }
    }

    private static void showBuildings(SimulationData data) {
        Map<String, List<Area>> groups = new LinkedHashMap<>();
        for (Area area : data.getAreas()) {
            if (inAnyCluster(data, area)) {
                groups.computeIfAbsent(placeName(area), k -> new ArrayList<>()).add(area);
            }
        }

        int overall = 0;
        for (Map.Entry<String, List<Area>> entry : groups.entrySet()) {
            List<Area> areas = entry.getValue();
            if (areas.get(0).isBuilding()) {
                System.out.println("\n" + entry.getKey() + " (" + plural(areas.size(), "floor") + ")");
                int total = 0;
                for (Area floor : areas) {
                    int janitors = countJanitorial(data, floor);
                    total += janitors;
                    System.out.println("  Floor " + floor.getFloors() + ". " + plural(janitors, "janitor")
                            + ", " + floor.getPersonnelCount() + " personnel (required "
                            + floor.getRequiredPersonnel() + ") - " + status(floor));
                }
                System.out.println("  Overall: " + plural(total, "janitor"));
                overall += total;
            } else {
                Area ground = areas.get(0);
                int staff = countJanitorial(data, ground);
                System.out.println("\n" + entry.getKey());
                System.out.println("  " + staff + " janitorial staff (required "
                        + ground.getRequiredPersonnel() + ") - " + status(ground));
                overall += staff;
            }
        }
        System.out.println("\nOverall janitorial staff in all clusters: " + overall);
    }

    private static void showSupervisors(SimulationData data) {
        for (Supervisor supervisor : data.getSupervisors()) {
            Cluster cluster = supervisor.getCluster();
            int staff = 0;
            for (Area area : cluster.getAreas()) {
                staff += countJanitorial(data, area);
            }
            System.out.println("\nSupervisor: " + supervisor.getName());
            System.out.println("  " + cluster.getName());
            printPlaces(cluster, "    ");
            System.out.println("    Janitorial staff in cluster: " + staff);
        }
    }

    private static void showStaff(SimulationData data) {
        System.out.println("\n1. Status");
        System.out.println("2. Assigned Area");
        System.out.println("3. Shift");
        int choice = readInt("Show staff by which category? ");

        if (choice == 1) {
            for (boolean regular : new boolean[] {true, false}) {
                System.out.println("\nStatus: " + (regular ? "Regular" : "Irregular"));
                for (Utility worker : data.getPersonnel()) {
                    if (worker.isRegular() == regular) System.out.println("  " + line(worker));
                }
            }
        } else if (choice == 2) {
            for (Area area : data.getAreas()) {
                System.out.println("\n" + area.getName());
                boolean any = false;
                for (Utility worker : data.getPersonnel()) {
                    if (worker.getAssignedArea() == area) {
                        System.out.println("  " + line(worker));
                        any = true;
                    }
                }
                if (!any) System.out.println("  (no one assigned)");
            }
        } else if (choice == 3) {
            for (boolean day : new boolean[] {true, false}) {
                System.out.println("\nShift: " + (day ? "Dayshift" : "Nightshift"));
                for (Utility worker : data.getPersonnel()) {
                    if (worker.isDayshift() == day) System.out.println("  " + line(worker));
                }
            }
        } else if (choice != 0) {
            System.out.println("Invalid choice.");
        }
    }

    // ---------------------------------------------------------------- 2. SUPERVISOR ACTIONS

    private static void supervisorActions(SimulationData data) {
        List<Supervisor> supervisors = data.getSupervisors();
        System.out.println("\n--- Supervisor Actions ---");
        for (int i = 0; i < supervisors.size(); i++) {
            System.out.println((i + 1) + ". " + supervisors.get(i).getName()
                    + " (" + supervisors.get(i).getCluster().getName() + ")");
        }
        int pick = readInt("Choose supervisor (0 = back): ");
        if (pick < 1 || pick > supervisors.size()) return;
        Supervisor supervisor = supervisors.get(pick - 1);

        int choice = -1;
        while (choice != 0) {
            System.out.println("\nSupervisor: " + supervisor.getName() + " ("
                    + supervisor.getCluster().getName() + ")");
            System.out.println("1. Check Coverage");
            System.out.println("2. Request Relief");
            System.out.println("3. Approve Overtime");
            System.out.println("4. Work");
            System.out.println("0. Back");
            choice = readInt("Choose: ");
            if (choice == 1) checkCoverage(supervisor);
            else if (choice == 2) requestRelief(data, supervisor);
            else if (choice == 3) approveOvertime(supervisor);
            else if (choice == 4) supervisor.work();
            else if (choice != 0) System.out.println("Invalid choice.");
        }
    }

    private static void checkCoverage(Supervisor supervisor) {
        List<Area> understaffed = supervisor.checkCoverage();
        System.out.println("\nCoverage of " + supervisor.getCluster().getName());
        for (Area area : supervisor.getCluster().getAreas()) {
            System.out.println("  " + area.getName() + ": " + area.getPersonnelCount() + "/"
                    + area.getRequiredPersonnel() + " - "
                    + (understaffed.contains(area) ? "UNDERSTAFFED" : "OK")
                    + (area.isBusy() ? " (busy, overtime approved)" : ""));
        }
        System.out.println("Understaffed areas: " + understaffed.size());
    }

    private static void requestRelief(SimulationData data, Supervisor supervisor) {
        List<Area> understaffed = supervisor.checkCoverage();
        if (understaffed.isEmpty()) {
            System.out.println("\nNo understaffed areas in " + supervisor.getCluster().getName()
                    + ". (Use 4. Attendance to mark someone absent first.)");
            return;
        }
        System.out.println();
        for (int i = 0; i < understaffed.size(); i++) {
            Area area = understaffed.get(i);
            System.out.println((i + 1) + ". " + area.getName() + " (" + area.getPersonnelCount() + "/"
                    + area.getRequiredPersonnel() + ")");
        }
        int pick = readInt("Request relief for which area? (0 = back): ");
        if (pick < 1 || pick > understaffed.size()) return;
        Area post = understaffed.get(pick - 1);

        List<Utility> before = new ArrayList<>(data.getRelievers());
        boolean assigned = supervisor.requestRelief(post, data.getRelievers());
        if (assigned) {
            for (Utility reliever : before) {
                if (!data.getRelievers().contains(reliever)) {
                    System.out.println("Relief assigned: " + reliever.getName() + " now covers " + post.getName() + ".");
                }
            }
            System.out.println(post.getName() + ": " + post.getPersonnelCount() + "/"
                    + post.getRequiredPersonnel() + " - " + status(post));
        } else {
            System.out.println("No reliever available for " + post.getName() + ". Relievers left in pool: "
                    + data.getRelievers().size());
        }
    }

    private static void approveOvertime(Supervisor supervisor) {
        List<Area> areas = supervisor.getCluster().getAreas();
        System.out.println();
        for (int i = 0; i < areas.size(); i++) {
            System.out.println((i + 1) + ". " + areas.get(i).getName()
                    + (areas.get(i).isBusy() ? " (already busy)" : ""));
        }
        int pick = readInt("Approve overtime for which area? (0 = back): ");
        if (pick < 1 || pick > areas.size()) return;
        supervisor.approveOvertime(areas.get(pick - 1));
    }

    // ---------------------------------------------------------------- 3. EMPLOYEE ACTIONS

    private static void employeeActions(SimulationData data) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Employee Actions ---");
            System.out.println("1. Janitorial Staff");
            System.out.println("2. Driver");
            System.out.println("3. Skilled Worker");
            System.out.println("0. Back");
            choice = readInt("Choose: ");
            if (choice == 1) {
                System.out.println("\n1. Janitor");
                System.out.println("2. Gardener");
                System.out.println("3. Grasscutter");
                System.out.println("4. Bagani");
                int sub = readInt("Choose: ");
                if (sub == 1) work(data, Janitor.class, "Janitor");
                else if (sub == 2) work(data, Gardener.class, "Gardener");
                else if (sub == 3) work(data, Grasscutter.class, "Grasscutter");
                else if (sub == 4) work(data, Bagani.class, "Bagani");
            } else if (choice == 2) {
                work(data, Driver.class, "Driver");
            } else if (choice == 3) {
                System.out.println("\n1. PPASkilledWorker");
                System.out.println("2. CSOOSkilledWorker");
                int sub = readInt("Choose: ");
                if (sub == 1) work(data, PPASkilledWorker.class, "PPA Skilled Worker");
                else if (sub == 2) work(data, CSOOSkilledWorker.class, "CSOO Skilled Worker");
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        }
    }

    // lists every worker of one class, then calls work() on the chosen one
    private static void work(SimulationData data, Class<?> type, String label) {
        List<Utility> workers = new ArrayList<>();
        for (Utility worker : data.getPersonnel()) {
            if (type.isInstance(worker)) workers.add(worker);
        }
        System.out.println("\n" + label + " list:");
        for (Utility worker : workers) {
            System.out.println("  " + worker.getId() + " | " + worker.getName() + " | " + role(worker)
                    + " | " + worker.getAssignedArea().getName());
        }
        int id = readInt("Enter ID to make them work (0 = back): ");
        for (Utility worker : workers) {
            if (worker.getId() == id) {
                if (worker.isAbsent()) {
                    System.out.println(worker.getName() + " is absent and cannot work.");
                } else {
                    System.out.print(worker.getName() + ": ");
                    worker.work();
                }
                return;
            }
        }
        if (id != 0) System.out.println("No " + label + " with that ID.");
    }

    // ---------------------------------------------------------------- 4. ATTENDANCE (extra)

    private static void attendance(SimulationData data) {
        int id = readInt("\nEnter employee ID (0 = back): ");
        for (Utility worker : data.getPersonnel()) {
            if (worker.getId() == id) {
                System.out.println(line(worker));
                int choice = readInt("1. Mark absent  2. Mark present: ");
                if (choice == 1) worker.setAbsent(true);
                else if (choice == 2) worker.setAbsent(false);
                else return;
                Area area = worker.getAssignedArea();
                System.out.println(worker.getName() + " is now " + (worker.isAbsent() ? "absent" : "present") + ".");
                System.out.println(area.getName() + ": " + area.getPersonnelCount() + "/"
                        + area.getRequiredPersonnel() + " - " + status(area));
                return;
            }
        }
        if (id != 0) System.out.println("No employee with that ID.");
    }

    // ---------------------------------------------------------------- helpers

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        } catch (NoSuchElementException e) {
            return 0; // input ended
        }
    }

    // "Bonoan Building - Floor 2" -> "Bonoan Building"
    private static String placeName(Area area) {
        String name = area.getName();
        int i = name.indexOf(" - Floor");
        return (i == -1) ? name : name.substring(0, i);
    }

    private static void printPlaces(Cluster cluster, String indent) {
        Set<String> buildings = new LinkedHashSet<>();
        Set<String> grounds = new LinkedHashSet<>();
        for (Area area : cluster.getAreas()) {
            if (area.isBuilding()) buildings.add(placeName(area));
            else grounds.add(placeName(area));
        }
        if (!buildings.isEmpty()) System.out.println(indent + "Buildings: " + String.join(", ", buildings));
        if (!grounds.isEmpty()) System.out.println(indent + "Grounds: " + String.join(", ", grounds));
    }

    private static boolean inAnyCluster(SimulationData data, Area area) {
        for (Cluster cluster : data.getClusters()) {
            if (cluster.contains(area)) return true;
        }
        return false;
    }

    // janitors on a floor, or gardeners and grasscutters on grounds (absent workers not counted)
    private static int countJanitorial(SimulationData data, Area area) {
        int count = 0;
        for (Utility worker : data.getPersonnel()) {
            if (worker.getAssignedArea() != area || worker.isAbsent()) continue;
            if (area.isBuilding() && worker instanceof Janitor) count++;
            else if (area.isGround() && (worker instanceof Gardener || worker instanceof Grasscutter)) count++;
        }
        return count;
    }

    private static String status(Area area) {
        return area.isUnderstaffed() ? "Understaffed" : "Has sufficient staff";
    }

    private static String plural(int n, String word) {
        return n + " " + word + (n == 1 ? "" : "s");
    }

    private static String role(Utility worker) {
        if (worker instanceof Janitor && worker.isIrregular()) return "Reliever";
        return worker.getClass().getSimpleName();
    }

    private static String line(Utility worker) {
        return worker.getId() + " | " + worker.getName() + " | " + role(worker) + " | "
                + (worker.isRegular() ? "Regular" : "Irregular") + " | " + worker.getAssignedArea().getName()
                + " | " + (worker.isDayshift() ? "Dayshift" : "Nightshift")
                + (worker.isAbsent() ? " | ABSENT" : "");
    }
}