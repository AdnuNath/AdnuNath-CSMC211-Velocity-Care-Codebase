
import java.util.ArrayList;
import java.util.List;

public class Cluster {

    private String name;
    private List<Area> areas = new ArrayList<>();
    private Supervisor supervisor;

    public Cluster(String name) {
        this.name = name;
    }

    public void addArea(Area area) {
        areas.add(area);
    }

    public boolean contains(Area area) {
        return areas.contains(area);
    }

    public void assignSupervisor(Supervisor supervisor) {
        this.supervisor = supervisor;
    }

    // Get understaffed areas
    public List<Area> understaffedAreas() {

        List<Area> understaffedAreas = new ArrayList<>();

        for (int i = 0; i < areas.size(); i++) {

            Area area = areas.get(i);

            if (area.isUnderstaffed()) {
                understaffedAreas.add(area);
            }
        }

        return understaffedAreas;
    }

    // Count personnel in the cluster
    public int totalPersonnel() {

        int total = 0;

        for (int i = 0; i < areas.size(); i++) {

            Area area = areas.get(i);

            total = total + area.getPersonnelCount();
        }

        return total;
    }

    // Getters
    public String getName() {
        return name;
    }

    public List<Area> getAreas() {
        return areas;
    }

    public Supervisor getSupervisor() {
        return supervisor;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }
}
