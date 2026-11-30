package housing;

import housing.model.Applicant;
import housing.model.HousingScheme;
import housing.strategy.PPREligibilityRule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class PPREligibilityRuleTest {

    private final PPREligibilityRule rule = new PPREligibilityRule();
    private final HousingScheme ppr = new HousingScheme("PPR", 3000, 6);

    @ParameterizedTest
    @CsvSource({"1000,true", "3000,true", "3001,false", "5000,false"})
    void isEligible_variousIncomes_matchesCeiling(double income, boolean expected) {
        Applicant ali = new Applicant("Ali", income, 4, false);
        assertEquals(expected, rule.isEligible(ali, ppr));
    }

    @Test
    void isEligible_highIncomeButOwnsProperty_returnsFalse() {
        Applicant owns = new Applicant("Ali", 4000, 4, true);
        Applicant noOwn = new Applicant("Ali", 4000, 4, false);
        assertFalse(rule.isEligible(owns, ppr));
        assertFalse(rule.isEligible(noOwn, ppr));
    }
}