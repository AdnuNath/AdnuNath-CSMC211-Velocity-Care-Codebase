public class Grasscutter extends JanitorialStaff {

    public Grasscutter(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift);
    }

    @Override
    public void work() {
        System.out.println("Grasscutter mows the grass on the grounds.");
    }

    @Override
    protected boolean canWorkIn(Area area) {
        return area.isGround();
    }
}
