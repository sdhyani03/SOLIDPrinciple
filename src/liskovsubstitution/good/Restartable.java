package liskovsubstitution.good;

public interface Restartable extends EndpointCapability{

    public void restart(String endpointId);
}
