public class Janitor extends JanitorialStaff {

    public Janitor(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift);
    }

    @Override
    public void work() {
        if (isIrregular()) {
            System.out.println("Reliever covers vacant area.");
        } else {
            System.out.println("Janitor cleans the floor.");
        }
    }

    @Override
    protected boolean canWorkIn(Area area) {
        return area.isBuilding();
    }
}
