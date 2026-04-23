package uk.ac.westminster.smartcampus.exceptions.mappers;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import uk.ac.westminster.smartcampus.exceptions.ResourceDependencyException;
import uk.ac.westminster.smartcampus.models.ErrorResponse;

/**
 * Maps ResourceDependencyException to HTTP 422 Unprocessable Entity
 * Handles invalid foreign key references in request payloads
 */
@Provider
public class ResourceDependencyExceptionMapper implements ExceptionMapper<ResourceDependencyException> {
    
    @Override
    public Response toResponse(ResourceDependencyException exception) {
        ErrorResponse error = new ErrorResponse(
            422,
            "INVALID_RESOURCE_REFERENCE",
            exception.getMessage()
        );
        
        return Response.status(422) // 422 Unprocessable Entity
                .entity(error)
                .build();
    }
}
