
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

        assignTo(assignedArea);
    }

    public abstract void work();

    // Set the worker's absence status
    public void setAbsent(boolean absent) {

        if (this.absent == absent) {
            return;
        }

        this.absent = absent;

        if (absent == true) {

            assignedArea.removePersonnel();

        } else {

            assignedArea.addPersonnel();
        }
    }

    // Move the worker to another area if qualified and available
    public boolean covers(Area post) {

        if (post != assignedArea) {

            if (canWorkIn(post)) {

                if (isAvailable()) {

                    assignTo(post);

                    return true;
                }
            }
        }

        return false;
    }

    // Only janitorial roles can override this method
    protected boolean canWorkIn(Area area) {

        return false;
    }

    // Assign the worker to an area
    public void assignTo(Area area) {

        if (assignedArea != null) {

            if (absent == false) {
                assignedArea.removePersonnel();
            }
        }

        assignedArea = area;

        if (absent == false) {
            area.addPersonnel();
        }
    }

    // Check if the worker is regular
    public boolean isRegular() {

        return regular;
    }

    // Check if the worker is irregular
    public boolean isIrregular() {

        if (regular == false) {
            return true;
        } else {
            return false;
        }
    }

    // Check if the worker is assigned to dayshift
    public boolean isDayshift() {

        return dayshift;
    }

    // Check if the worker is assigned to nightshift
    public boolean isNightshift() {

        if (dayshift == false) {
            return true;
        } else {
            return false;
        }
    }

    // Check if the worker is available
    public boolean isAvailable() {

        if (absent == false && assignedArea.isBusy() == false) {
            return true;
        } else {
            return false;
        }
    }

    // Getters
    public int getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public Area getAssignedArea() {

        return assignedArea;
    }

    public boolean isAbsent() {

        return absent;
    }
}
