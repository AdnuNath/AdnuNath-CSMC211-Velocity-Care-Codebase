public abstract class SkilledWorker extends Utility {
    private String office;

    public SkilledWorker(int id, String name, boolean regular, Area assignedArea, boolean dayshift,
                         String office) {
        super(id, name, regular, assignedArea, dayshift);
        this.office = office;
    }

    //Getter
    public String getOffice() {
        return office;
    }
}
