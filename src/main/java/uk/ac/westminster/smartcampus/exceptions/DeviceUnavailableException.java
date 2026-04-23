package uk.ac.westminster.smartcampus.exceptions;

/**
 * Exception thrown when attempting operations on a sensor in MAINTENANCE mode
 * HTTP Status: 403 Forbidden
 */
public class DeviceUnavailableException extends RuntimeException {
    private String deviceId;
    private String currentStatus;

    public DeviceUnavailableException(String deviceId, String currentStatus) {
        super(String.format("Device '%s' is currently %s and cannot accept new readings", 
                deviceId, currentStatus));
        this.deviceId = deviceId;
        this.currentStatus = currentStatus;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }
}
