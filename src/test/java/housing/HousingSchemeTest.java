package housing;

import housing.model.HousingScheme;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HousingSchemeTest {

    @Test
    void constructor_negativeIncomeCeiling_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new HousingScheme("PPR", -5, 6));
    }

    @Test
    void getSchemeDetails_pprScheme_containsName() {
        HousingScheme ppr = new HousingScheme("PPR KL", 3000, 6);
        assertTrue(ppr.getSchemeDetails().contains("PPR KL"));
    }
}