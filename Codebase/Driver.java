public class Driver extends Utility {
    private String route;

    public Driver(int id, String name, boolean regular, Area assignedArea, boolean dayshift, String route) {
        super(id, name, regular, assignedArea, dayshift);
        this.route = route;
    }

    public void transport() {
        System.out.println("Driver transports passengers along route " + route + ".");
    }

    @Override
    public void work() {
        transport();
    }
}
