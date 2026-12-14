public class CSOOSkilledWorker extends SkilledWorker {

    public CSOOSkilledWorker(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift, "CSOO");
    }

    @Override
    public void work() {
        System.out.println("CSOO skilled worker works for the CSOO office.");
    }
}
