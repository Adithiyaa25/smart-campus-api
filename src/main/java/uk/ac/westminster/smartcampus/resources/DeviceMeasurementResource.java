package uk.ac.westminster.smartcampus.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uk.ac.westminster.smartcampus.exceptions.DeviceUnavailableException;
import uk.ac.westminster.smartcampus.models.DeviceMeasurement;
import uk.ac.westminster.smartcampus.models.IoTDevice;
import uk.ac.westminster.smartcampus.storage.CampusDataRepository;

import java.net.URI;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DeviceMeasurementResource {
    
    private final String deviceId;
    private final CampusDataRepository repository = CampusDataRepository.getInstance();
    
    public DeviceMeasurementResource(String deviceId) {
        this.deviceId = deviceId;
    }
    
    @GET
    public Response getMeasurementHistory() {
        List<DeviceMeasurement> history = repository.retrieveMeasurementHistory(deviceId);
        return Response.ok(history).build();
    }
    
    @POST
    public Response recordNewMeasurement(DeviceMeasurement measurement) {
        IoTDevice device = repository.findDeviceById(deviceId).orElse(null);
        if (device == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        if (device.isUnderMaintenance()) {
            throw new DeviceUnavailableException(deviceId, device.getOperationalStatus());
        }
        
        DeviceMeasurement recorded = repository.recordMeasurement(deviceId, measurement);
        
        URI location = URI.create("/api/v1/sensors/" + deviceId + "/readings/" + recorded.getMeasurementId());
        return Response.created(location).entity(recorded).build();
    }
}
