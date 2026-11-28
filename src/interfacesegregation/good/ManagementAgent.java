package interfacesegregation.good;

public class ManagementAgent implements ScriptExecutor, PatchManager{
    @Override
    public void installPatch(String patchId) {

    }

    @Override
    public void executeScript(String script) {

    }
}
