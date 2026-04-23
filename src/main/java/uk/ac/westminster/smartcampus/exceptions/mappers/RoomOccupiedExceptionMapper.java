package uk.ac.westminster.smartcampus.exceptions.mappers;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import uk.ac.westminster.smartcampus.exceptions.RoomOccupiedException;
import uk.ac.westminster.smartcampus.models.ErrorResponse;

/**
 * Maps RoomOccupiedException to HTTP 409 Conflict response
 * Prevents deletion of rooms with active sensors
 */
@Provider
public class RoomOccupiedExceptionMapper implements ExceptionMapper<RoomOccupiedException> {
    
    @Override
    public Response toResponse(RoomOccupiedException exception) {
        ErrorResponse error = new ErrorResponse(
            409,
            "ROOM_OCCUPIED_CONFLICT",
            exception.getMessage()
        );
        
        return Response.status(Response.Status.CONFLICT)
                .entity(error)
                .build();
    }
}
