
public class Area {

    private String name;
    private int personnelCount;
    private boolean busy;
    private boolean building;
    private int floors;
    private int requiredPersonnel;

    public Area(String name, boolean busy, boolean building, int floors, int requiredPersonnel) {

        this.name = name;
        this.busy = busy;
        this.building = building;
        this.floors = floors;
        this.requiredPersonnel = requiredPersonnel;
    }

    // Methods

    // Check if area is understaffed
    public boolean isUnderstaffed() {

        if (personnelCount < requiredPersonnel) {
            return true;
        } else {
            return false;
        }
    }

    // Check if area is busy
    public boolean isBusy() {

        return busy;
    }

    // Check if area is building
    public boolean isBuilding() {

        return building;
    }

    // Check if area is ground
    public boolean isGround() {

        if (building == false) {
            return true;
        } else {
            return false;
        }
    }

    // Add personnel to the area
    void addPersonnel() {
        personnelCount++;
    }

    // Remove personnel from the area
    void removePersonnel() {
        personnelCount--;
    }

    // Getters

    public String getName() {
        return name;
    }

    public int getFloors() {
        return floors;
    }

    public int getPersonnelCount() {
        return personnelCount;
    }

    public int getRequiredPersonnel() {
        return requiredPersonnel;
    }

    // Setters

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }
}
