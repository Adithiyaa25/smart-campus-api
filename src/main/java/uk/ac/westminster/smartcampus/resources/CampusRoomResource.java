package uk.ac.westminster.smartcampus.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uk.ac.westminster.smartcampus.exceptions.RoomOccupiedException;
import uk.ac.westminster.smartcampus.models.CampusRoom;
import uk.ac.westminster.smartcampus.storage.CampusDataRepository;

import java.net.URI;
import java.util.Collection;

/**
 * PART 2: Room Management Resource
 * Handles CRUD operations for campus rooms
 * Base Path: /api/v1/rooms
 */
@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CampusRoomResource {
    
    private final CampusDataRepository repository = CampusDataRepository.getInstance();
    
    /**
     * PART 2.1: GET all rooms
     * Endpoint: GET /api/v1/rooms
     */
    @GET
    public Response getAllRooms() {
        Collection<CampusRoom> rooms = repository.retrieveAllRooms();
        return Response.ok(rooms).build();
    }
    
    /**
     * PART 2.1: GET single room by ID
     * Endpoint: GET /api/v1/rooms/{roomId}
     */
    @GET
    @Path("/{roomId}")
    public Response getRoomById(@PathParam("roomId") String roomId) {
        return repository.findRoomById(roomId)
                .map(room -> Response.ok(room).build())
                .orElse(Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorMessage("Room not found: " + roomId))
                        .build());
    }
    
    /**
     * PART 2.1: Create a new room
     * Endpoint: POST /api/v1/rooms
     */
    @POST
    public Response createRoom(CampusRoom room) {
        // Validate input
        if (room.getRoomIdentifier() == null || room.getRoomIdentifier().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(createErrorMessage("Room identifier is required"))
                    .build();
        }
        
        // Check for duplicate
        if (repository.roomExists(room.getRoomIdentifier())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(createErrorMessage("Room already exists: " + room.getRoomIdentifier()))
                    .build();
        }
        
        // Register the room
        CampusRoom created = repository.registerRoom(room);
        
        // Return 201 Created with Location header
        URI location = URI.create("/api/v1/rooms/" + created.getRoomIdentifier());
        return Response.created(location)
                .entity(created)
                .build();
    }
    
    /**
     * PART 2.2: Delete a room (with business logic constraint)
     * Endpoint: DELETE /api/v1/rooms/{roomId}
     * 
     * Business Rule: Cannot delete room if it has active sensors
     */
    @DELETE
    @Path("/{roomId}")
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        // Check if room exists
        CampusRoom room = repository.findRoomById(roomId).orElse(null);
        if (room == null) {
            // Idempotent: Deleting non-existent resource returns 404
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(createErrorMessage("Room not found: " + roomId))
                    .build();
        }
        
        // Business Constraint: Check for active sensors
        if (room.hasSensorsInstalled()) {
            throw new RoomOccupiedException(roomId, room.getInstalledSensorIds().size());
        }
        
        // Safe to delete
        repository.removeRoom(roomId);
        
        return Response.noContent().build(); // 204 No Content
    }
    
    // Helper method for error messages
    private Object createErrorMessage(String message) {
        return new java.util.HashMap<String, String>() {{
            put("error", message);
        }};
    }
}
