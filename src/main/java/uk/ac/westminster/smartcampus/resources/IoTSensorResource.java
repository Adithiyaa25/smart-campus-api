package uk.ac.westminster.smartcampus.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uk.ac.westminster.smartcampus.exceptions.ResourceDependencyException;
import uk.ac.westminster.smartcampus.models.IoTDevice;
import uk.ac.westminster.smartcampus.storage.CampusDataRepository;

import java.net.URI;
import java.util.Collection;
import java.util.List;

/**
 * PART 3: Sensor/Device Management Resource
 * PART 4: Includes sub-resource locator for device readings
 * Base Path: /api/v1/sensors
 */
@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class IoTSensorResource {
    
    private final CampusDataRepository repository = CampusDataRepository.getInstance();
    
    /**
     * PART 3.2: GET all sensors with optional type filtering
     * Endpoint: GET /api/v1/sensors?type={category}
     */
    @GET
    public Response getAllSensors(@QueryParam("type") String deviceCategory) {
        // If category filter is provided, use it
        if (deviceCategory != null && !deviceCategory.trim().isEmpty()) {
            List<IoTDevice> filtered = repository.searchDevicesByCategory(deviceCategory);
            return Response.ok(filtered).build();
        }
        
        // Otherwise return all sensors
        Collection<IoTDevice> allDevices = repository.retrieveAllDevices();
        return Response.ok(allDevices).build();
    }
    
    /**
     * GET single sensor by ID
     * Endpoint: GET /api/v1/sensors/{sensorId}
     */
    @GET
    @Path("/{sensorId}")
    public Response getSensorById(@PathParam("sensorId") String sensorId) {
        return repository.findDeviceById(sensorId)
                .map(device -> Response.ok(device).build())
                .orElse(Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorMessage("Sensor not found: " + sensorId))
                        .build());
    }
    
    /**
     * PART 3.1: Create a new sensor with room validation
     * Endpoint: POST /api/v1/sensors
     * 
     * Validates that the referenced roomId exists before registration
     */
    @POST
    public Response createSensor(IoTDevice device) {
        // Validate required fields
        if (device.getDeviceIdentifier() == null || device.getDeviceIdentifier().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(createErrorMessage("Device identifier is required"))
                    .build();
        }
        
        if (device.getAssignedRoomId() == null || device.getAssignedRoomId().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(createErrorMessage("Room assignment is required"))
                    .build();
        }
        
        // CRITICAL: Validate that the referenced room exists
        if (!repository.roomExists(device.getAssignedRoomId())) {
            throw new ResourceDependencyException(
                "IoT Sensor", 
                "Room", 
                device.getAssignedRoomId()
            );
        }
        
        // Check for duplicate
        if (repository.findDeviceById(device.getDeviceIdentifier()).isPresent()) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(createErrorMessage("Sensor already exists: " + device.getDeviceIdentifier()))
                    .build();
        }
        
        // Register the sensor
        IoTDevice created = repository.registerDevice(device);
        
        // Return 201 Created with Location header
        URI location = URI.create("/api/v1/sensors/" + created.getDeviceIdentifier());
        return Response.created(location)
                .entity(created)
                .build();
    }
    
    /**
     * Delete a sensor
     * Endpoint: DELETE /api/v1/sensors/{sensorId}
     */
    @DELETE
    @Path("/{sensorId}")
    public Response deleteSensor(@PathParam("sensorId") String sensorId) {
        if (!repository.findDeviceById(sensorId).isPresent()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(createErrorMessage("Sensor not found: " + sensorId))
                    .build();
        }
        
        repository.removeDevice(sensorId);
        return Response.noContent().build();
    }
    
    /**
     * PART 4.1: Sub-Resource Locator for Sensor Readings
     * Delegates to DeviceMeasurementResource for nested operations
     * Path: /api/v1/sensors/{sensorId}/readings
     */
    @Path("/{sensorId}/readings")
    public DeviceMeasurementResource getMeasurementResource(@PathParam("sensorId") String sensorId) {
        // Validate sensor exists before delegating
        repository.findDeviceById(sensorId).orElseThrow(() -> 
            new WebApplicationException("Sensor not found: " + sensorId, Response.Status.NOT_FOUND)
        );
        
        // Return instance of sub-resource with context
        return new DeviceMeasurementResource(sensorId);
    }
    
    // Helper method
    private Object createErrorMessage(String message) {
        return new java.util.HashMap<String, String>() {{
            put("error", message);
        }};
    }
}
