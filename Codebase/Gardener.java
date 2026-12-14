public class Gardener extends JanitorialStaff {

    public Gardener(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift);
    }

    @Override
    public void work() {
        System.out.println("Gardener tends the plants on the grounds.");
    }

    @Override
    protected boolean canWorkIn(Area area) {
        return area.isGround();
    }
}
