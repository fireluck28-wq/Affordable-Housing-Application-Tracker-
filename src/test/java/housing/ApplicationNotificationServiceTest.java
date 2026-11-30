package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.observer.ApplicationNotificationService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationNotificationServiceTest {

    @Test
    void onStatusChanged_approved_oneRecorded() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        HousingApplication app = new HousingApplication(ali, ppr);

        ApplicationNotificationService notifier = new ApplicationNotificationService();
        app.addObserver(notifier);
        app.updateStatus("APPROVED");

        assertEquals(1, notifier.getNotifications().size());
    }
}
