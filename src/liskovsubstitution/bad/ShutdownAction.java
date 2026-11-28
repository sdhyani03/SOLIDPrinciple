package liskovsubstitution.bad;

public class ShutdownAction implements RemoteAction{
    @Override
    public void execute(String endpoint) {
        System.out.println("Shutdown application.....");
    }
}
