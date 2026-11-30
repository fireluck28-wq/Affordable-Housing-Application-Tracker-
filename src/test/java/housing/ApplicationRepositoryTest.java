package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.repository.ApplicationRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationRepositoryTest {

    private HousingApplication buildApplication() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        return new HousingApplication(ali, ppr);
    }

    @Test
    void loadAll_freshRepository_returnsEmpty() {
        ApplicationRepository repo = new ApplicationRepository();
        assertTrue(repo.loadAll().isEmpty());
    }

    @Test
    void update_sameId_statusReplaced() {
        ApplicationRepository repo = new ApplicationRepository();
        HousingApplication app = buildApplication();
        repo.save("APP-1", app);

        app.updateStatus("APPROVED");
        repo.update("APP-1", app);

        assertEquals("APPROVED", repo.loadAll().get(0).getStatus());
    }

    @Test
    void save_blankId_throwsException() {
        ApplicationRepository repo = new ApplicationRepository();
        HousingApplication app = buildApplication();
        assertThrows(IllegalArgumentException.class, () -> repo.save("", app));
    }

    @Test
    void save_nullApplication_throwsException() {
        ApplicationRepository repo = new ApplicationRepository();
        assertThrows(IllegalArgumentException.class, () -> repo.save("APP-1", null));
    }
}