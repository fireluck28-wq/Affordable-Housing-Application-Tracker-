package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.service.PriorityService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * Documents a known limitation: ranking ignores submission date.
 * This test is intentionally left failing.
 */
class PriorityServiceLimitationTest {

    @Test
    void rankApplication_equalScores_shouldOrderBySubmissionDate() {
        PriorityService service = new PriorityService();
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);

        Applicant older = new Applicant("Older", 2000, 4, false);
        Applicant newer = new Applicant("Newer", 2000, 4, false);

        HousingApplication appOld = new HousingApplication(older, ppr);
        HousingApplication appNew = new HousingApplication(newer, ppr);

        List<HousingApplication> ranked =
                service.rankApplication(Arrays.asList(appNew, appOld));

        assertEquals(appOld, ranked.get(0));
    }
}
