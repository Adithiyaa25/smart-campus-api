package uk.ac.westminster.smartcampus.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.Map;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class ApiDiscoveryResource {

    @GET
    public Response getApiMetadata() {
        Map<String, Object> metadata = new HashMap<>();

        metadata.put("apiVersion", "v1.0");
        metadata.put("serviceName", "Smart Campus Management API");
        metadata.put("description", "RESTful API for managing campus rooms and IoT sensors");

        Map<String, String> contact = new HashMap<>();
        contact.put("administrator", "Campus IT Department");
        contact.put("email", "smartcampus@westminster.ac.uk");
        contact.put("supportHours", "Mon-Fri 9:00-17:00 GMT");
        metadata.put("contact", contact);

        Map<String, String> resources = new HashMap<>();
        resources.put("rooms", "/api/v1/rooms");
        resources.put("sensors", "/api/v1/sensors");
        resources.put("discovery", "/api/v1");
        metadata.put("availableResources", resources);

        metadata.put("status", "operational");
        metadata.put("timestamp", System.currentTimeMillis());

        return Response.ok(metadata).build();
    }
}