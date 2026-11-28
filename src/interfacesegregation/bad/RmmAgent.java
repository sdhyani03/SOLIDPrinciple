package interfacesegregation.bad;

public interface RmmAgent {

    void collectTelemetry();
    void executeScript();
    void installPatch();
    void restartEndpoint();
    void monitorService();
}
