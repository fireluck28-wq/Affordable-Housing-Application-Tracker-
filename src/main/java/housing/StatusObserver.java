package housing;

/**
 * Observer that reacts to status changes of a housing application.
 */
public interface StatusObserver {
    /**
     * Called when the status of an application changes.
     *
     * @param application the application whose status changed
     * @param newStatus   the new status value
     */
    void onStatusChanged(HousingApplication application, String newStatus);
}
