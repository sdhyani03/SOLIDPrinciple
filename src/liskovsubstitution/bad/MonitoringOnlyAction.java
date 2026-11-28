package liskovsubstitution.bad;


public class MonitoringOnlyAction implements RemoteAction {
    @Override
    public void execute(String endpoint) {
        System.out.println("Remote actions not supported");
    }
}
