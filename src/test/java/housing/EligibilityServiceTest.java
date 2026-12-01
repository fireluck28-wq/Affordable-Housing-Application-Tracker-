package housing;

import housing.model.Applicant;
import housing.model.HousingScheme;
import housing.service.EligibilityService;
import housing.strategy.PPREligibilityRule;
import housing.strategy.RMPREligibilityRule;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EligibilityServiceTest {

    @Test
    void checkEligibility_pprIncome2500_returnsTrue() {
        Applicant ali = new Applicant("Ali", 2500, 4, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        EligibilityService service = new EligibilityService(new PPREligibilityRule());
        assertTrue(service.checkEligibility(ali, ppr));
    }

    @Test
    void checkEligibility_ownsProperty_returnsFalse() {
        Applicant ali = new Applicant("Ali", 2500, 4, true);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        EligibilityService service = new EligibilityService(new PPREligibilityRule());
        assertFalse(service.checkEligibility(ali, ppr));
    }

    @Test
    void checkEligibility_switchStrategy_outcomeFlips() {
        Applicant ali = new Applicant("Ali", 5000, 4, true);
        HousingScheme scheme = new HousingScheme("RPR", 3000, 6);
        EligibilityService service = new EligibilityService(new PPREligibilityRule());

        assertFalse(service.checkEligibility(ali, scheme));

        service.setRule(new RMPREligibilityRule());
        assertTrue(service.checkEligibility(ali, scheme));
    }

    @Test
    void checkEligibility_nullApplicant_throwsException() {
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        EligibilityService service = new EligibilityService(new PPREligibilityRule());
        assertThrows(IllegalArgumentException.class,
                () -> service.checkEligibility(null, ppr));
    }
}
