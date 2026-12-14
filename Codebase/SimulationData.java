import java.util.ArrayList;
import java.util.List;

public class SimulationData {
    private List<Area> areas;
    private List<Cluster> clusters;
    private List<Utility> personnel = new ArrayList<>();
    private List<Utility> relievers = new ArrayList<>(); // pool used by Supervisor.requestRelief
    private List<Supervisor> supervisors = new ArrayList<>();

    public SimulationData() {
        boolean regular = true;
        boolean irregular = false;
        boolean day = true;
        boolean night = false;

        // Areas: name, busy, building, floors, requiredPersonnel
        Area gymF1 = new Area("University Gym - Floor 1", false, true, 1, 3);
        Area courtF1 = new Area("Covered Court - Floor 1", false, true, 1, 3);
        Area bonoanF1 = new Area("Bonoan Building - Floor 1", false, true, 1, 3);
        Area bonoanF2 = new Area("Bonoan Building - Floor 2", false, true, 2, 3);
        Area bonoanF3 = new Area("Bonoan Building - Floor 3", false, true, 3, 3);
        Area bonoanF4 = new Area("Bonoan Building - Floor 4", false, true, 4, 3);
        Area arrupeF1 = new Area("Arrupe Building - Floor 1", false, true, 1, 3);
        Area arrupeF2 = new Area("Arrupe Building - Floor 2", false, true, 2, 3);
        Area arrupeF3 = new Area("Arrupe Building - Floor 3", false, true, 3, 3);
        Area arrupeF4 = new Area("Arrupe Building - Floor 4", false, true, 4, 3);
        Area libraryF1 = new Area("James O'Brien Library - Floor 1", false, true, 1, 3);
        Area libraryF2 = new Area("James O'Brien Library - Floor 2", false, true, 2, 3);
        Area libraryF3 = new Area("James O'Brien Library - Floor 3", false, true, 3, 3);
        Area richieF1 = new Area("Richie Fernando Hall - Floor 1", false, true, 1, 3);
        Area phelanF1 = new Area("Phelan - Floor 1", false, true, 1, 3);
        Area phelanF2 = new Area("Phelan - Floor 2", false, true, 2, 3);
        Area phelanF3 = new Area("Phelan - Floor 3", false, true, 3, 3);
        Area xavierGrounds = new Area("Xavier Grounds", false, false, 0, 2);
        Area footballField = new Area("Football Field", false, false, 0, 2);
        Area campusWide = new Area("Campus-wide Operations", false, false, 0, 0);

        // Clusters
        Cluster clusterA = new Cluster("Cluster A");
        Cluster clusterB = new Cluster("Cluster B");
        Cluster clusterC = new Cluster("Cluster C");
        Cluster clusterD = new Cluster("Cluster D");

        clusterA.addArea(gymF1);
        clusterA.addArea(courtF1);
        clusterA.addArea(bonoanF1);
        clusterA.addArea(bonoanF2);
        clusterA.addArea(bonoanF3);
        clusterA.addArea(bonoanF4);
        clusterB.addArea(arrupeF1);
        clusterB.addArea(arrupeF2);
        clusterB.addArea(arrupeF3);
        clusterB.addArea(arrupeF4);
        clusterB.addArea(libraryF1);
        clusterB.addArea(libraryF2);
        clusterB.addArea(libraryF3);
        clusterC.addArea(richieF1);
        clusterC.addArea(phelanF1);
        clusterC.addArea(phelanF2);
        clusterC.addArea(phelanF3);
        clusterD.addArea(xavierGrounds);
        clusterD.addArea(footballField);

        areas = List.of(gymF1, courtF1, bonoanF1, bonoanF2, bonoanF3, bonoanF4, arrupeF1, arrupeF2, arrupeF3, arrupeF4, libraryF1, libraryF2, libraryF3, richieF1, phelanF1, phelanF2, phelanF3, xavierGrounds, footballField, campusWide);
        clusters = List.of(clusterA, clusterB, clusterC, clusterD);

        // Janitors: ID, Name, Status, Assigned Area, Shift
        personnel.add(new Janitor(1, "Alden Abad", regular, gymF1, night));
        personnel.add(new Janitor(2, "Rogelio Alonzo", regular, gymF1, night));
        personnel.add(new Janitor(3, "Marvin Andaya", regular, gymF1, day));
        personnel.add(new Janitor(4, "Joel Aquino", regular, courtF1, day));
        personnel.add(new Janitor(5, "Renato Arce", regular, courtF1, day));
        personnel.add(new Janitor(6, "Edgar Arevalo", regular, courtF1, night));
        personnel.add(new Janitor(7, "Ramil Austria", regular, bonoanF1, night));
        personnel.add(new Janitor(8, "Nestor Baguio", regular, bonoanF1, day));
        personnel.add(new Janitor(9, "Mario Balderama", regular, bonoanF1, day));
        personnel.add(new Janitor(10, "Rudy Bautista", regular, bonoanF1, day));
        personnel.add(new Janitor(11, "Noel Beltran", regular, bonoanF2, night));
        personnel.add(new Janitor(12, "Arman Bernal", regular, bonoanF2, night));
        personnel.add(new Janitor(13, "Cesar Bonifacio", regular, bonoanF2, day));
        personnel.add(new Janitor(14, "Ramon Borja", regular, bonoanF2, day));
        personnel.add(new Janitor(15, "Jun Cabral", regular, bonoanF3, day));
        personnel.add(new Janitor(16, "Rogelio Cabrera", regular, bonoanF3, night));
        personnel.add(new Janitor(17, "Danilo Calma", regular, bonoanF3, night));
        personnel.add(new Janitor(18, "Oscar Camacho", regular, bonoanF4, day));
        personnel.add(new Janitor(19, "Lito Campos", regular, bonoanF4, day));
        personnel.add(new Janitor(20, "Ernesto Castillo", regular, bonoanF4, day));
        personnel.add(new Janitor(21, "Rene Castro", regular, arrupeF1, night));
        personnel.add(new Janitor(22, "Dante Chavez", regular, arrupeF1, night));
        personnel.add(new Janitor(23, "Mario Cordero", regular, arrupeF1, day));
        personnel.add(new Janitor(24, "Rogelio Cruz", regular, arrupeF1, day));
        personnel.add(new Janitor(25, "Allan Dela Cruz", regular, arrupeF2, day));
        personnel.add(new Janitor(26, "Edwin Dizon", regular, arrupeF2, night));
        personnel.add(new Janitor(27, "Ramil Domingo", regular, arrupeF2, night));
        personnel.add(new Janitor(28, "Rogelio Enriquez", regular, arrupeF2, day));
        personnel.add(new Janitor(29, "Arnel Escobar", regular, arrupeF3, day));
        personnel.add(new Janitor(30, "Romy Espiritu", regular, arrupeF3, day));
        personnel.add(new Janitor(31, "Ramon Estrella", regular, arrupeF3, night));
        personnel.add(new Janitor(32, "Mario Evangelista", regular, arrupeF4, night));
        personnel.add(new Janitor(33, "Joel Fajardo", regular, arrupeF4, day));
        personnel.add(new Janitor(34, "Dennis Fernandez", regular, arrupeF4, day));
        personnel.add(new Janitor(35, "Rogelio Flores", regular, libraryF1, day));
        personnel.add(new Janitor(36, "Nestor Francisco", regular, libraryF1, night));
        personnel.add(new Janitor(37, "Mario Garcia", regular, libraryF1, night));
        personnel.add(new Janitor(38, "Edwin Gonzales", regular, libraryF1, day));
        personnel.add(new Janitor(39, "Rene Gomez", regular, libraryF2, day));
        personnel.add(new Janitor(40, "Ramil Gutierrez", regular, libraryF2, day));
        personnel.add(new Janitor(41, "Rudy Hernandez", regular, libraryF2, night));
        personnel.add(new Janitor(42, "Mario Herrera", regular, libraryF3, night));
        personnel.add(new Janitor(43, "Joel Ignacio", regular, libraryF3, day));
        personnel.add(new Janitor(44, "Rogelio Jimenez", regular, libraryF3, day));
        personnel.add(new Janitor(45, "Edgar Lacson", regular, richieF1, day));
        personnel.add(new Janitor(46, "Nestor Lagman", regular, richieF1, night));
        personnel.add(new Janitor(47, "Rene Lara", regular, richieF1, night));
        personnel.add(new Janitor(48, "Mario Lorenzo", regular, phelanF1, day));
        personnel.add(new Janitor(49, "Rogelio Lopez", regular, phelanF1, day));
        personnel.add(new Janitor(50, "Arnel Luna", regular, phelanF1, day));
        personnel.add(new Janitor(51, "Danilo Macaraeg", regular, phelanF1, night));
        personnel.add(new Janitor(52, "Ramon Manalo", regular, phelanF2, night));
        personnel.add(new Janitor(53, "Edwin Mendoza", regular, phelanF2, day));
        personnel.add(new Janitor(54, "Mario Mercado", regular, phelanF2, day));
        personnel.add(new Janitor(55, "Joel Miranda", regular, phelanF2, day));
        personnel.add(new Janitor(56, "Rudy Morales", regular, phelanF3, night));
        personnel.add(new Janitor(57, "Rene Navarro", regular, phelanF3, night));
        personnel.add(new Janitor(58, "Nestor Ocampo", regular, phelanF3, day));

        // Gardeners
        personnel.add(new Gardener(59, "Lorenzo Pascual", regular, xavierGrounds, day));
        personnel.add(new Gardener(61, "Teodoro Salazar", regular, footballField, day));

        // Grasscutters
        personnel.add(new Grasscutter(60, "Emilio Ramos", regular, xavierGrounds, day));
        personnel.add(new Grasscutter(62, "Felipe Soriano", regular, footballField, day));

        // Bagani
        personnel.add(new Bagani(63, "Carlo Mendoza", regular, campusWide, day));
        personnel.add(new Bagani(64, "Mark Villanueva", regular, campusWide, day));
        personnel.add(new Bagani(65, "Joshua Reyes", regular, campusWide, day));

        // Drivers
        personnel.add(new Driver(66, "Ramon Aquino", regular, campusWide, day, "Campus-wide transport route"));
        personnel.add(new Driver(67, "Dennis Valdez", regular, campusWide, night, "Campus-wide transport route"));

        // CSOO skilled workers
        personnel.add(new CSOOSkilledWorker(68, "Daniel Cruz", regular, gymF1, day));
        personnel.add(new CSOOSkilledWorker(69, "Patrick Ramos", regular, bonoanF4, night));
        personnel.add(new CSOOSkilledWorker(70, "Miguel Santos", regular, libraryF1, day));

        // PPA skilled workers
        personnel.add(new PPASkilledWorker(71, "Adrian Flores", regular, courtF1, night));
        personnel.add(new PPASkilledWorker(72, "Kevin Garcia", regular, bonoanF2, day));
        personnel.add(new PPASkilledWorker(73, "Nathan Lim", regular, bonoanF4, day));
        personnel.add(new PPASkilledWorker(74, "Gabriel Torres", regular, arrupeF2, night));
        personnel.add(new PPASkilledWorker(75, "Francis Dela Cruz", regular, arrupeF4, day));
        personnel.add(new PPASkilledWorker(76, "Ethan Bautista", regular, libraryF2, day));
        personnel.add(new PPASkilledWorker(77, "Kyle Navarro", regular, richieF1, night));
        personnel.add(new PPASkilledWorker(78, "Vincent Lopez", regular, phelanF2, day));

        // Relievers (irregular)
        relievers.add(new Janitor(79, "Christian Morales", irregular, campusWide, day));
        relievers.add(new Janitor(80, "Andrew Gomez", irregular, campusWide, day));
        relievers.add(new Janitor(81, "Paolo Herrera", irregular, campusWide, day));
        relievers.add(new Janitor(82, "Luis Mendoza", irregular, campusWide, night));
        relievers.add(new Janitor(83, "Rafael Perez", irregular, campusWide, night));
        relievers.add(new Janitor(84, "James Garcia", irregular, campusWide, night));
        personnel.addAll(relievers);

        // Supervisors
        Supervisor supA = new Supervisor(85, "Roberto Fernandez", regular, campusWide, day, clusterA);
        personnel.add(supA);
        supervisors.add(supA);
        Supervisor supB = new Supervisor(86, "Antonio Rivera", regular, campusWide, day, clusterB);
        personnel.add(supB);
        supervisors.add(supB);
        Supervisor supC = new Supervisor(87, "Joseph Castillo", regular, campusWide, day, clusterC);
        personnel.add(supC);
        supervisors.add(supC);
        Supervisor supD = new Supervisor(88, "Manuel Santiago", regular, campusWide, day, clusterD);
        personnel.add(supD);
        supervisors.add(supD);
    }

    //Getters
    public List<Area> getAreas() {
        return areas;
    }

    public List<Cluster> getClusters() {
        return clusters;
    }

    public List<Utility> getPersonnel() {
        return personnel;
    }

    public List<Utility> getRelievers() {
        return relievers;
    }

    public List<Supervisor> getSupervisors() {
        return supervisors;
    }
}