package uk.ac.westminster.smartcampus.models;

import java.util.Objects;
import java.util.UUID;

/**
 * Represents a single measurement event captured by a sensor
 * Immutable record of historical sensor data
 */
public class DeviceMeasurement {
    private String measurementId;
    private long recordedTimestamp;
    private double measuredValue;

    // Default Constructor
    public DeviceMeasurement() {
        this.measurementId = UUID.randomUUID().toString();
        this.recordedTimestamp = System.currentTimeMillis();
    }

    // Parameterized Constructor
    public DeviceMeasurement(double measuredValue) {
        this.measurementId = UUID.randomUUID().toString();
        this.recordedTimestamp = System.currentTimeMillis();
        this.measuredValue = measuredValue;
    }

    // Full Constructor (for testing/specific scenarios)
    public DeviceMeasurement(String measurementId, long recordedTimestamp, double measuredValue) {
        this.measurementId = measurementId;
        this.recordedTimestamp = recordedTimestamp;
        this.measuredValue = measuredValue;
    }

    // Getters and Setters
    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
    }

    public long getRecordedTimestamp() {
        return recordedTimestamp;
    }

    public void setRecordedTimestamp(long recordedTimestamp) {
        this.recordedTimestamp = recordedTimestamp;
    }

    public double getMeasuredValue() {
        return measuredValue;
    }

    public void setMeasuredValue(double measuredValue) {
        this.measuredValue = measuredValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DeviceMeasurement that = (DeviceMeasurement) o;
        return Objects.equals(measurementId, that.measurementId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(measurementId);
    }

    @Override
    public String toString() {
        return "DeviceMeasurement{" +
                "measurementId='" + measurementId + '\'' +
                ", recordedTimestamp=" + recordedTimestamp +
                ", measuredValue=" + measuredValue +
                '}';
    }
}
