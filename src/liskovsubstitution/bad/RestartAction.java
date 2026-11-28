package liskovsubstitution.bad;


public class RestartAction implements RemoteAction {
    @Override
    public void execute(String endpoint) {
        System.out.println("Restarting application....");
    }
}
