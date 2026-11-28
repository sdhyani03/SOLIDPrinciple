package model;

import java.time.Instant;

public record Telemetry(String telemetryId, String endpointId, String organizationId, String agentVersion, String operatingSystem,
                        String hostname, String ipAddress, double cpuUsagePercentage, double memoryUsagePercentage, double diskUsagePercentage, boolean endpointOnline, String healthStatus, Instant collectedAt, Instant receivedAt) {
}
