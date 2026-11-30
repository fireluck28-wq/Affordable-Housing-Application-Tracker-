package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.observer.ApplicationNotificationService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HousingApplicationTest {

    private HousingApplication buildApplication() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        HousingScheme ppr = new HousingScheme("PPR KL", 3000, 6);
        return new HousingApplication(ali, ppr);
    }

    @Test
    void updateStatus_toApproved_statusChanged() {
        HousingApplication app = buildApplication();
        app.updateStatus("APPROVED");
        assertEquals("APPROVED", app.getStatus());
    }

    @Test
    void updateStatus_observedChange_observerNotified() {
        HousingApplication app = buildApplication();
        ApplicationNotificationService notifier = new ApplicationNotificationService();
        app.addObserver(notifier);

        app.updateStatus("APPROVED");

        assertEquals(1, notifier.getNotifications().size());
    }

    @Test
    void constructor_nullScheme_throwsException() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        assertThrows(IllegalArgumentException.class,
                () -> new HousingApplication(ali, null));
    }
}
