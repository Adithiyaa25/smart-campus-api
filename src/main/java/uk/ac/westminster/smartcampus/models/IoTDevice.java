package uk.ac.westminster.smartcampus.models;

import java.util.Objects;

/**
 * Represents an IoT sensor device deployed in a campus room
 * Tracks sensor type, operational status, and current readings
 */
public class IoTDevice {
    private String deviceIdentifier;
    private String deviceCategory;
    private String operationalStatus;
    private double latestReading;
    private String assignedRoomId;

    // Default Constructor
    public IoTDevice() {
        this.operationalStatus = "ACTIVE";
        this.latestReading = 0.0;
    }

    // Parameterized Constructor
    public IoTDevice(String deviceIdentifier, String deviceCategory, String assignedRoomId) {
        this.deviceIdentifier = deviceIdentifier;
        this.deviceCategory = deviceCategory;
        this.assignedRoomId = assignedRoomId;
        this.operationalStatus = "ACTIVE";
        this.latestReading = 0.0;
    }

    // Getters and Setters
    public String getDeviceIdentifier() {
        return deviceIdentifier;
    }

    public void setDeviceIdentifier(String deviceIdentifier) {
        this.deviceIdentifier = deviceIdentifier;
    }

    public String getDeviceCategory() {
        return deviceCategory;
    }

    public void setDeviceCategory(String deviceCategory) {
        this.deviceCategory = deviceCategory;
    }

    public String getOperationalStatus() {
        return operationalStatus;
    }

    public void setOperationalStatus(String operationalStatus) {
        this.operationalStatus = operationalStatus;
    }

    public double getLatestReading() {
        return latestReading;
    }

    public void setLatestReading(double latestReading) {
        this.latestReading = latestReading;
    }

    public String getAssignedRoomId() {
        return assignedRoomId;
    }

    public void setAssignedRoomId(String assignedRoomId) {
        this.assignedRoomId = assignedRoomId;
    }

    // Utility Methods
    public boolean isOperational() {
        return "ACTIVE".equalsIgnoreCase(this.operationalStatus);
    }

    public boolean isUnderMaintenance() {
        return "MAINTENANCE".equalsIgnoreCase(this.operationalStatus);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IoTDevice ioTDevice = (IoTDevice) o;
        return Objects.equals(deviceIdentifier, ioTDevice.deviceIdentifier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deviceIdentifier);
    }

    @Override
    public String toString() {
        return "IoTDevice{" +
                "deviceIdentifier='" + deviceIdentifier + '\'' +
                ", deviceCategory='" + deviceCategory + '\'' +
                ", operationalStatus='" + operationalStatus + '\'' +
                ", latestReading=" + latestReading +
                ", assignedRoomId='" + assignedRoomId + '\'' +
                '}';
    }
}
