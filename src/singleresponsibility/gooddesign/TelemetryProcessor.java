package singleresponsibility.gooddesign;

import model.Telemetry;

public class TelemetryProcessor {

    private TelemetryValidator telemetryValidator;
    private TelemetryRepository telemetryRepository;
    private TelemetryThresholdMonitor telemetryThresholdMonitor;

    public TelemetryProcessor(TelemetryValidator telemetryValidator, TelemetryRepository telemetryRepository, TelemetryThresholdMonitor telemetryThresholdMonitor) {
        this.telemetryValidator = telemetryValidator;
        this.telemetryRepository = telemetryRepository;
        this.telemetryThresholdMonitor = telemetryThresholdMonitor;
    }

    public void process(Telemetry telemetry){
        telemetryValidator.validate(telemetry);
        telemetryRepository.save(telemetry);
        telemetryThresholdMonitor.evaluate(telemetry);
    }
}
