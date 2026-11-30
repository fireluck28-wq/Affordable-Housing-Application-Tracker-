package housing.observer;

import housing.model.HousingApplication;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer that records every status change as a notification message.
 */
public class ApplicationNotificationService implements StatusObserver {
    private List<String> notifications = new ArrayList<>();

    @Override
    public void onStatusChanged(HousingApplication application, String newStatus) {
        if (application == null) {
            throw new IllegalArgumentException("Application must not be null");
        }
        String message = application.getApplicant().getName() + " -> " + newStatus;
        notifications.add(message);
    }

    /**
     * Returns all recorded notifications.
     *
     * @return the list of notification messages
     */
    public List<String> getNotifications() {
        return new ArrayList<>(notifications);
    }
}