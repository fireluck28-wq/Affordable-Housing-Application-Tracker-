package housing;

import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.service.PriorityService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

class PriorityServiceTest {

    private HousingApplication app(String name, double income, int size) {
        Applicant a = new Applicant(name, income, size, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        return new HousingApplication(a, ppr);
    }

    @Test
    void calculatePriority_lowerIncome_scoresHigher() {
        PriorityService service = new PriorityService();
        HousingApplication poor = app("Poor", 800, 4);
        HousingApplication rich = app("Rich", 2800, 4);
        assertTrue(service.calculatePriority(poor) > service.calculatePriority(rich));
    }

    @Test
    void calculatePriority_nullApplication_throwsException() {
        PriorityService service = new PriorityService();
        assertThrows(IllegalArgumentException.class, () -> service.calculatePriority(null));
    }

    @Test
    void rankApplication_threeApplications_sortedDescending() {
        PriorityService service = new PriorityService();
        HousingApplication a = app("A", 2800, 2);
        HousingApplication b = app("B", 800, 5);
        HousingApplication c = app("C", 1500, 3);

        List<HousingApplication> ranked = service.rankApplication(Arrays.asList(a, b, c));

        assertEquals(b, ranked.get(0));
        assertEquals(c, ranked.get(1));
        assertEquals(a, ranked.get(2));
    }

    @Test
    void rankApplication_nullList_throwsException() {
        PriorityService service = new PriorityService();
        assertThrows(IllegalArgumentException.class, () -> service.rankApplication(null));
    }
}