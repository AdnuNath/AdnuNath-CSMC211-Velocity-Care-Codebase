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

    //Methods
    public boolean isUnderstaffed() {
        return personnelCount < requiredPersonnel;
    }

    public boolean isBusy() {
        return busy;
    }

    public boolean isBuilding() {
        return building;
    }

    public boolean isGround() {
        return !building;
    }
    
   //Getters
    public String getName() {
        return name;
    }

    public int getFloors() {
        return floors;
    }

    public int getPersonnelCount() {
        return personnelCount;
    }

    //Setters
    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }
    
    //Called by Utility
    void addPersonnel() {
        personnelCount++;
    }

    void removePersonnel() {
        personnelCount--;
    }
    
}

