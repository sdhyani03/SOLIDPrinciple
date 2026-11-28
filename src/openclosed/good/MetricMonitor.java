package openclosed.good;

import model.Telemetry;

public interface MetricMonitor {
    public void monitor(Telemetry telemetry);
}
