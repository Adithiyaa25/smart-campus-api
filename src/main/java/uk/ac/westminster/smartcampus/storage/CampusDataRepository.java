package uk.ac.westminster.smartcampus.storage;

import uk.ac.westminster.smartcampus.models.CampusRoom;
import uk.ac.westminster.smartcampus.models.IoTDevice;
import uk.ac.westminster.smartcampus.models.DeviceMeasurement;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Thread-safe in-memory data repository for the Smart Campus system
 * Implements Singleton pattern to ensure single instance across the application
 * Uses ConcurrentHashMap for thread-safety without explicit synchronization
 */
public class CampusDataRepository {
    
    // Singleton Instance
    private static CampusDataRepository instance;
    
    // Thread-safe storage containers
    private final Map<String, CampusRoom> roomRegistry;
    private final Map<String, IoTDevice> deviceRegistry;
    private final Map<String, List<DeviceMeasurement>> measurementArchive;
    
    // Private constructor to enforce singleton
    private CampusDataRepository() {
        this.roomRegistry = new ConcurrentHashMap<>();
        this.deviceRegistry = new ConcurrentHashMap<>();
        this.measurementArchive = new ConcurrentHashMap<>();
        initializeSampleData();
    }
    
    /**
     * Get singleton instance (thread-safe lazy initialization)
     */
    public static synchronized CampusDataRepository getInstance() {
        if (instance == null) {
            instance = new CampusDataRepository();
        }
        return instance;
    }
    
    // ==================== ROOM OPERATIONS ====================
    
    public Collection<CampusRoom> retrieveAllRooms() {
        return new ArrayList<>(roomRegistry.values());
    }
    
    public Optional<CampusRoom> findRoomById(String roomId) {
        return Optional.ofNullable(roomRegistry.get(roomId));
    }
    
    public CampusRoom registerRoom(CampusRoom room) {
        roomRegistry.put(room.getRoomIdentifier(), room);
        return room;
    }
    
    public boolean removeRoom(String roomId) {
        return roomRegistry.remove(roomId) != null;
    }
    
    public boolean roomExists(String roomId) {
        return roomRegistry.containsKey(roomId);
    }
    
    // ==================== SENSOR/DEVICE OPERATIONS ====================
    
    public Collection<IoTDevice> retrieveAllDevices() {
        return new ArrayList<>(deviceRegistry.values());
    }
    
    public Optional<IoTDevice> findDeviceById(String deviceId) {
        return Optional.ofNullable(deviceRegistry.get(deviceId));
    }
    
    public IoTDevice registerDevice(IoTDevice device) {
        deviceRegistry.put(device.getDeviceIdentifier(), device);
        
        // Update room's sensor list
        String roomId = device.getAssignedRoomId();
        findRoomById(roomId).ifPresent(room -> {
            room.attachSensor(device.getDeviceIdentifier());
        });
        
        return device;
    }
    
    public boolean removeDevice(String deviceId) {
        IoTDevice device = deviceRegistry.remove(deviceId);
        if (device != null) {
            // Clean up room reference
            findRoomById(device.getAssignedRoomId()).ifPresent(room -> {
                room.detachSensor(deviceId);
            });
            // Clean up measurement history
            measurementArchive.remove(deviceId);
            return true;
        }
        return false;
    }
    
    public List<IoTDevice> searchDevicesByCategory(String category) {
        return deviceRegistry.values().stream()
                .filter(device -> device.getDeviceCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    // ==================== MEASUREMENT OPERATIONS ====================
    
    public List<DeviceMeasurement> retrieveMeasurementHistory(String deviceId) {
        return measurementArchive.getOrDefault(deviceId, new ArrayList<>());
    }
    
    public DeviceMeasurement recordMeasurement(String deviceId, DeviceMeasurement measurement) {
        measurementArchive.computeIfAbsent(deviceId, k -> new ArrayList<>()).add(measurement);
        
        // Update the device's latest reading
        findDeviceById(deviceId).ifPresent(device -> {
            device.setLatestReading(measurement.getMeasuredValue());
        });
        
        return measurement;
    }
    
    // ==================== UTILITY METHODS ====================
    
    public void clearAllData() {
        roomRegistry.clear();
        deviceRegistry.clear();
        measurementArchive.clear();
    }
    
    /**
     * Initialize sample data for testing purposes
     */
    private void initializeSampleData() {
        // Sample Rooms
        CampusRoom lib301 = new CampusRoom("LIB-301", "Library Quiet Study Area", 40);
        CampusRoom lect5 = new CampusRoom("LECT-B5", "Lecture Hall B5", 120);
        
        registerRoom(lib301);
        registerRoom(lect5);
        
        // Sample Sensors
        IoTDevice tempSensor1 = new IoTDevice("TEMP-LIB-001", "Temperature", "LIB-301");
        tempSensor1.setLatestReading(22.5);
        
        IoTDevice co2Sensor1 = new IoTDevice("CO2-LIB-001", "CO2", "LIB-301");
        co2Sensor1.setLatestReading(450.0);
        
        IoTDevice occSensor1 = new IoTDevice("OCC-LECT-001", "Occupancy", "LECT-B5");
        occSensor1.setLatestReading(75.0);
        
        registerDevice(tempSensor1);
        registerDevice(co2Sensor1);
        registerDevice(occSensor1);
        
        // Sample Readings
        recordMeasurement("TEMP-LIB-001", new DeviceMeasurement(22.5));
        recordMeasurement("TEMP-LIB-001", new DeviceMeasurement(22.8));
        recordMeasurement("CO2-LIB-001", new DeviceMeasurement(445.0));
    }
}
