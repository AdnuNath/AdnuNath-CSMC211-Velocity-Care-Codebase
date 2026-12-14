public class PPASkilledWorker extends SkilledWorker {

    public PPASkilledWorker(int id, String name, boolean regular, Area assignedArea, boolean dayshift) {
        super(id, name, regular, assignedArea, dayshift, "PPA");
    }

    @Override
    public void work() {
        System.out.println("PPA skilled worker works for the PPA office.");
    }
}
