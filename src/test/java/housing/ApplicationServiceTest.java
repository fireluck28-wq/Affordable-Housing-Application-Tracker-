package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.repository.ApplicationRepository;
import housing.service.ApplicationService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationServiceTest {

    private HousingApplication buildApplication() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        return new HousingApplication(ali, ppr);
    }

    @Test
    void submitApplication_validApplicant_oneStored() {
        ApplicationService service = new ApplicationService(new ApplicationRepository());
        service.submitApplication(buildApplication());
        assertEquals(1, service.getApplications().size());
    }

    @Test
    void submitApplication_validApplicant_idStartsWithApp() {
        ApplicationService service = new ApplicationService(new ApplicationRepository());
        String id = service.submitApplication(buildApplication());
        assertTrue(id.startsWith("APP-"));
    }

    @Test
    void getApplications_twoSubmitted_sizeTwo() {
        ApplicationService service = new ApplicationService(new ApplicationRepository());
        service.submitApplication(buildApplication());
        service.submitApplication(buildApplication());
        assertEquals(2, service.getApplications().size());
    }
}