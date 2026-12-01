package housing;

import housing.model.Applicant;
import housing.model.HousingScheme;
import housing.strategy.RMREligibilityRule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class RMREligibilityRuleTest {

    private final RMREligibilityRule rule = new RMREligibilityRule();
    private final HousingScheme rpr = new HousingScheme("RPR", 5000, 6);

    @ParameterizedTest
    @CsvSource({"4,true", "6,true", "7,false"})
    void isEligible_variousHouseholdSizes_matchesLimit(int size, boolean expected) {
        Applicant ali = new Applicant("Ali", 1000, size, false);
        assertEquals(expected, rule.isEligible(ali, rpr));
    }

    @Test
    void isEligible_nullApplicant_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> rule.isEligible(null, rpr));
    }

    @Test
    void isEligible_nullScheme_throwsException() {
        Applicant ali = new Applicant("Ali", 1000, 4, false);
        assertThrows(IllegalArgumentException.class,
                () -> rule.isEligible(ali, null));
    }
}