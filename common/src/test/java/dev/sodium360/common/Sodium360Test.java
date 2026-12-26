package dev.sodium360.common;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class Sodium360Test {
    @Test
    void messageNamesLoader() {
        assertTrue(Sodium360.startupMessage("Fabric").contains("on Fabric"));
    }

    @Test
    void blankLoaderRejected() {
        assertThrows(IllegalArgumentException.class, () -> Sodium360.startupMessage(" "));
    }
}
