package housing;

import housing.model.Applicant;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicantTest {

    @Test
    void constructor_validDetails_fieldsStored() {
        Applicant ali = new Applicant("Ali", 2000, 4, true);
        assertEquals("Ali", ali.getName());
        assertEquals(2000, ali.getMonthlyIncome());
        assertEquals(4, ali.getHouseholdSize());
        assertTrue(ali.ownsProperty());
    }

    @Test
    void constructor_allFields_assertAllPasses() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        assertAll(
                () -> assertEquals("Ali", ali.getName()),
                () -> assertEquals(2000, ali.getMonthlyIncome()),
                () -> assertEquals(4, ali.getHouseholdSize()),
                () -> assertFalse(ali.ownsProperty())
        );
    }

    @Test
    void setMonthlyIncome_negativeValue_throwsException() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        assertThrows(IllegalArgumentException.class, () -> ali.setMonthlyIncome(-1));
    }

    @Test
    void setHouseholdSize_zeroValue_throwsException() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        assertThrows(IllegalArgumentException.class, () -> ali.setHouseholdSize(0));
    }
}
