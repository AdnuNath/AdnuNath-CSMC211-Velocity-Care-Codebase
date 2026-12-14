
import java.util.List;

public class Supervisor extends Utility {

    private Cluster cluster;

    public Supervisor(int id, String name, boolean regular, Area assignedArea, boolean dayshift, Cluster cluster) {

        super(id, name, regular, assignedArea, dayshift);

        this.cluster = cluster;

        cluster.assignSupervisor(this);
    }

    // Understaffed Area Checking
    public List<Area> checkCoverage() {

        return cluster.understaffedAreas();
    }

    // Request Relief
    public boolean requestRelief(Area area, List<Utility> list) {

        if (!cluster.contains(area)) {

            System.out.println("Area " + area.getName() + " is not part of the cluster.");

            return false;
        }

        for (int i = 0; i < list.size(); i++) {

            Utility worker = list.get(i);

            if (worker.isIrregular()) {

                if (worker.covers(area)) {

                    list.remove(worker);

                    return true;
                }
            }
        }

        return false;
    }

    // Approve Overtime
    public void approveOvertime(Area area) {

        if (cluster.contains(area)) {

            area.setBusy(true);

            System.out.println("Overtime approved for " + area.getName() + ".");

        } else {

            System.out.println(area.getName() + " is not in this supervisor's cluster.");
        }
    }

    // Getter
    public Cluster getCluster() {

        return cluster;
    }

    @Override
    public void work() {

        System.out.println("Supervisor oversees the cluster.");
    }
}
