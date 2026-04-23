package uk.ac.westminster.smartcampus.exceptions.mappers;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import uk.ac.westminster.smartcampus.models.ErrorResponse;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Global exception mapper - catches unexpected server errors
 * while preserving proper HTTP status codes for known web exceptions.
 */
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    private static final Logger LOGGER = Logger.getLogger(GlobalExceptionMapper.class.getName());

    @Override
    public Response toResponse(Throwable exception) {

        // Preserve standard JAX-RS errors like 404 / 405 / 400
        if (exception instanceof WebApplicationException webEx) {
            int status = webEx.getResponse().getStatus();

            ErrorResponse error = new ErrorResponse(
                    status,
                    "REQUEST_ERROR",
                    webEx.getMessage() != null ? webEx.getMessage() : "Request could not be processed."
            );

            return Response.status(status)
                    .entity(error)
                    .build();
        }

        // Log real unexpected server errors
        LOGGER.log(Level.SEVERE, "Unexpected error occurred", exception);

        ErrorResponse error = new ErrorResponse(
                500,
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred. Please contact the system administrator."
        );

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(error)
                .build();
    }
}