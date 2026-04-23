package uk.ac.westminster.smartcampus.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a physical room in the Smart Campus
 * Contains metadata and references to deployed sensors
 */
public class CampusRoom {
    private String roomIdentifier;
    private String roomLabel;
    private int maxOccupancy;
    private List<String> installedSensorIds;

    // Default Constructor
    public CampusRoom() {
        this.installedSensorIds = new ArrayList<>();
    }

    // Parameterized Constructor
    public CampusRoom(String roomIdentifier, String roomLabel, int maxOccupancy) {
        this.roomIdentifier = roomIdentifier;
        this.roomLabel = roomLabel;
        this.maxOccupancy = maxOccupancy;
        this.installedSensorIds = new ArrayList<>();
    }

    // Getters and Setters
    public String getRoomIdentifier() {
        return roomIdentifier;
    }

    public void setRoomIdentifier(String roomIdentifier) {
        this.roomIdentifier = roomIdentifier;
    }

    public String getRoomLabel() {
        return roomLabel;
    }

    public void setRoomLabel(String roomLabel) {
        this.roomLabel = roomLabel;
    }

    public int getMaxOccupancy() {
        return maxOccupancy;
    }

    public void setMaxOccupancy(int maxOccupancy) {
        this.maxOccupancy = maxOccupancy;
    }

    public List<String> getInstalledSensorIds() {
        return installedSensorIds;
    }

    public void setInstalledSensorIds(List<String> installedSensorIds) {
        this.installedSensorIds = installedSensorIds;
    }

    // Utility Methods
    public void attachSensor(String sensorId) {
        if (!this.installedSensorIds.contains(sensorId)) {
            this.installedSensorIds.add(sensorId);
        }
    }

    public void detachSensor(String sensorId) {
        this.installedSensorIds.remove(sensorId);
    }

    public boolean hasSensorsInstalled() {
        return !this.installedSensorIds.isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CampusRoom that = (CampusRoom) o;
        return Objects.equals(roomIdentifier, that.roomIdentifier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomIdentifier);
    }

    @Override
    public String toString() {
        return "CampusRoom{" +
                "roomIdentifier='" + roomIdentifier + '\'' +
                ", roomLabel='" + roomLabel + '\'' +
                ", maxOccupancy=" + maxOccupancy +
                ", sensorCount=" + installedSensorIds.size() +
                '}';
    }
}
