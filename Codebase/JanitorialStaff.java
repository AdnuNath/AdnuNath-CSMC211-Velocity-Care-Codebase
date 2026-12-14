public abstract class JanitorialStaff extends Utility {

    public JanitorialStaff(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift);
    }

    @Override
    public void work() {
        System.out.println("Janitorial staff cleans the floor or grounds.");
    }
}
