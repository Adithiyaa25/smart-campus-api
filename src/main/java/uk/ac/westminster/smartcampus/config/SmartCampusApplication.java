package uk.ac.westminster.smartcampus.config;

import org.glassfish.jersey.server.ResourceConfig;

/**
 * Jersey configuration for servlet-container deployment.
 *
 * The servlet mapping in web.xml is /api/* so the final base URL becomes:
 * /smart-campus-api/api/v1
 */
public class SmartCampusApplication extends ResourceConfig {

    public SmartCampusApplication() {
        // Resources
        register(uk.ac.westminster.smartcampus.resources.ApiDiscoveryResource.class);
        register(uk.ac.westminster.smartcampus.resources.CampusRoomResource.class);
        register(uk.ac.westminster.smartcampus.resources.IoTSensorResource.class);

        // Exception mappers
        register(uk.ac.westminster.smartcampus.exceptions.mappers.RoomOccupiedExceptionMapper.class);
        register(uk.ac.westminster.smartcampus.exceptions.mappers.ResourceDependencyExceptionMapper.class);
        register(uk.ac.westminster.smartcampus.exceptions.mappers.DeviceUnavailableExceptionMapper.class);
        register(uk.ac.westminster.smartcampus.exceptions.mappers.GlobalExceptionMapper.class);

        // Filters
        register(uk.ac.westminster.smartcampus.filters.RequestResponseLogger.class);

        // JSON support feature
        packages("org.glassfish.jersey.jackson");
    }
}
