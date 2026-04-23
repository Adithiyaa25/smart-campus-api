package uk.ac.westminster.smartcampus.exceptions.mappers;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import uk.ac.westminster.smartcampus.exceptions.DeviceUnavailableException;
import uk.ac.westminster.smartcampus.models.ErrorResponse;

/**
 * Maps DeviceUnavailableException to HTTP 403 Forbidden
 * Prevents operations on sensors in MAINTENANCE or OFFLINE status
 */
@Provider
public class DeviceUnavailableExceptionMapper implements ExceptionMapper<DeviceUnavailableException> {
    
    @Override
    public Response toResponse(DeviceUnavailableException exception) {
        ErrorResponse error = new ErrorResponse(
            403,
            "DEVICE_UNAVAILABLE",
            exception.getMessage()
        );
        
        return Response.status(Response.Status.FORBIDDEN)
                .entity(error)
                .build();
    }
}
