package singleresponsibility.baddesign;

import model.Telemetry;

public class TelemetryService {

    public void receiveTelemetry(Telemetry telemetry){
        //receive telemetry
    }

    public void validateTelemetry(Telemetry telemetry){
        // validate telemetry
    }

    public void saveTelemetry(Telemetry telemetry){
        //Save Telemetry
    }
    public void checkThresholds(Telemetry telemetry){
        //check cpu, disk and memory threshold
    }

    public void sendAlert(Telemetry telemetry){
        //send alert to the technician
    }
}
