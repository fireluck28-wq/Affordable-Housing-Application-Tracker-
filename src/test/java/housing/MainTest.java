package housing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void main_validRun_completesWithoutException() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}