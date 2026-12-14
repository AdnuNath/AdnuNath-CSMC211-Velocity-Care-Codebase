public abstract class Utility {
    private int id;
    private String name;
    protected Area assignedArea;
    private boolean regular;
    private boolean dayshift;
    private boolean absent;

    public Utility(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        this.id = id;
        this.name = name;
        this.regular = regular;
        this.dayshift = dayshift;
        this.assignedArea = assignedArea;
    }

    public abstract void work();

    public void setAbsent(boolean absent) {
        if (this.absent == absent) return;
        this.absent = absent;
        if (absent) {
            assignedArea.removePersonnel();
        } else {
            assignedArea.addPersonnel();
        }
    }

    //only janitor can change this. so both are protected.
    protected boolean canWorkIn(Area area) {
        return false;
    }

    public void assignTo(Area area) {
        if (assignedArea != null && !absent) {
            assignedArea.removePersonnel();
        }
        assignedArea = area;
        if (!absent) {
            assignedArea.addPersonnel();
        }
    }

    public boolean covers(Area area) {
        if (area != assignedArea && canWorkIn(area) && isAvailable()) {
            assignTo(area);
            return true;
        }
        return false;
    }

    public boolean isAvailable() {
        return !absent && assignedArea.isBusy();
    }

    public boolean isRegular() {
        return regular;
    }

    public boolean isIrregular() {
        return !regular;
    }

    public boolean isDayshift() {
        return dayshift;
    }

    public boolean isNightshift() {
        return !dayshift;
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Area getAssignedArea() {
        return assignedArea;
    }

}
