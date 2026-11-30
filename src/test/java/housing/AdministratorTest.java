package housing;

import housing.model.Administrator;
import housing.model.Applicant;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdministratorTest {

    @Test
    void constructor_validName_nameAndRoleStored() {
        Administrator admin = new Administrator("Siti");
        assertAll(
                () -> assertEquals("Siti", admin.getName()),
                () -> assertEquals("ADMIN", admin.getRole())
        );
    }

    @Test
    void constructor_blankName_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> new Administrator(""));
    }

    @Test
    void reviewApplication_validStatus_statusUpdated() {
        Applicant ali = new Applicant("Ali", 2000, 4, false);
        HousingScheme ppr = new HousingScheme("PPR", 3000, 6);
        HousingApplication app = new HousingApplication(ali, ppr);

        Administrator admin = new Administrator("Siti");
        admin.reviewApplication(app, "APPROVED");

        assertEquals("APPROVED", app.getStatus());
    }

    @Test
    void reviewApplication_nullApplication_throwsException() {
        Administrator admin = new Administrator("Siti");
        assertThrows(IllegalArgumentException.class,
                () -> admin.reviewApplication(null, "APPROVED"));
    }
}
