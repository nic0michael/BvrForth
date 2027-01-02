package za.co.bvr.forth.loopstack;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.UUID;
import org.junit.jupiter.api.Test;

class LoopTest {

    @Test
    void should_generate_guid_when_loop_is_created_and_id_is_reset() {
        Loop loop = new Loop();

        String initialLoopId = loop.getLoopId();
        assertNotNull(initialLoopId);
        assertDoesNotThrow(() -> UUID.fromString(initialLoopId));

        loop.setLoopId();

        assertNotNull(loop.getLoopId());
        assertDoesNotThrow(() -> UUID.fromString(loop.getLoopId()));
        assertNotEquals(initialLoopId, loop.getLoopId());
    }
}
