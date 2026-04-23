package uk.ac.westminster.smartcampus.exceptions;

/**
 * Exception thrown when attempting to delete a room that still has active sensors
 * HTTP Status: 409 Conflict
 */
public class RoomOccupiedException extends RuntimeException {
    private String roomId;
    private int sensorCount;

    public RoomOccupiedException(String roomId, int sensorCount) {
        super(String.format("Room '%s' cannot be deleted: %d active sensor(s) still deployed", 
                roomId, sensorCount));
        this.roomId = roomId;
        this.sensorCount = sensorCount;
    }

    public String getRoomId() {
        return roomId;
    }

    public int getSensorCount() {
        return sensorCount;
    }
}
