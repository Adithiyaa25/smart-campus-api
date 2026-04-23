package uk.ac.westminster.smartcampus.exceptions;

/**
 * Exception thrown when a resource references a non-existent dependency
 * Example: Creating a sensor with invalid roomId
 * HTTP Status: 422 Unprocessable Entity
 */
public class ResourceDependencyException extends RuntimeException {
    private String resourceType;
    private String dependencyType;
    private String invalidReference;

    public ResourceDependencyException(String resourceType, String dependencyType, String invalidReference) {
        super(String.format("Cannot create %s: Referenced %s '%s' does not exist in the system", 
                resourceType, dependencyType, invalidReference));
        this.resourceType = resourceType;
        this.dependencyType = dependencyType;
        this.invalidReference = invalidReference;
    }

    public String getResourceType() {
        return resourceType;
    }

    public String getDependencyType() {
        return dependencyType;
    }

    public String getInvalidReference() {
        return invalidReference;
    }
}
