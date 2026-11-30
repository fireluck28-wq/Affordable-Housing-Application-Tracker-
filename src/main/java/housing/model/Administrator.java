package housing.model;

/**
 * An administrator who can review and update application statuses.
 */
public class Administrator extends User {

    /**
     * Creates an administrator.
     *
     * @param name the administrator's name
     */
    public Administrator(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    /**
     * Updates the status of an application.
     *
     * @param application the application to update
     * @param newStatus   the new status
     */
    public void reviewApplication(HousingApplication application, String newStatus) {
        if (application == null) {
            throw new IllegalArgumentException("Application must not be null");
        }
        application.updateStatus(newStatus);
    }
}