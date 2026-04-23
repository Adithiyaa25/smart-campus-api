package uk.ac.westminster.smartcampus.filters;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.logging.Logger;

/**
 * Cross-cutting logging filter for API observability
 * Logs all incoming requests and outgoing responses
 * Implements both ContainerRequestFilter and ContainerResponseFilter
 */
@Provider
public class RequestResponseLogger implements ContainerRequestFilter, ContainerResponseFilter {
    
    private static final Logger LOGGER = Logger.getLogger(RequestResponseLogger.class.getName());
    
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        String method = requestContext.getMethod();
        String path = requestContext.getUriInfo().getPath();
        
        LOGGER.info(String.format(">>> INCOMING REQUEST: %s %s", method, path));
    }
    
    @Override
    public void filter(ContainerRequestContext requestContext, 
                       ContainerResponseContext responseContext) throws IOException {
        String method = requestContext.getMethod();
        String path = requestContext.getUriInfo().getPath();
        int statusCode = responseContext.getStatus();
        
        LOGGER.info(String.format("<<< OUTGOING RESPONSE: %s %s -> HTTP %d", 
                method, path, statusCode));
    }
}
