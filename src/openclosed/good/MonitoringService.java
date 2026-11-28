package openclosed.good;

import model.Telemetry;

public class MonitoringService {

    public void monitor(MetricMonitor metricMonitor, Telemetry telemetry){
        metricMonitor.monitor(telemetry);
    }
}
