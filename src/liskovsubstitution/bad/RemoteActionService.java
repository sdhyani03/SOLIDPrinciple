package liskovsubstitution.bad;

public class RemoteActionService {

    public void performAction(RemoteAction remoteAction, String endpoint){
        remoteAction.execute(endpoint);
    }
}
