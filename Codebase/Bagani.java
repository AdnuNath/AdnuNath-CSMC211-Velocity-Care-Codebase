public class Bagani extends JanitorialStaff {

    public Bagani(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift);
    }

    @Override
    public void work() {
        System.out.println("Bagani handles heavy load transfers across the campus.");
    }

    @Override
    protected boolean canWorkIn(Area area) {
        return true;
    }
}
