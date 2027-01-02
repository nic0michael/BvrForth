package za.co.bvr.forth.loopstack;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import java.util.List;
import org.junit.jupiter.api.Test;

class LoopTest {

    @Test
    void should_keep_child_loop_when_added_to_parent() {
        Loop parent = new Loop();
        Loop child = new Loop();

        parent.addChildLoop(child);

        assertEquals(List.of(child), parent.getChildLoops());
        assertSame(child, parent.getChildLoops().get(0));
    }

    @Test
    void should_set_default_loop_count_limit_when_created() {
        Loop loop = new Loop();

        assertEquals(5, loop.loopCountLimit);
    }

    @Test
    void should_set_all_loop_fields_and_generate_id_when_created_with_fields() {
        Loop loop = new Loop("DUP +", 2, 7, "COUNTED");

        assertEquals("DUP +", loop.line);
        assertEquals(2, loop.loopPointer);
        assertEquals(0, loop.loopCount);
        assertEquals(7, loop.loopCountLimit);
        assertEquals("COUNTED", loop.loopType);
        assertNotNull(loop.getLoopId());
        assertDoesNotThrow(() -> UUID.fromString(loop.getLoopId()));
    }

    @Test
    void should_store_line_when_set_through_setter() {
        Loop loop = new Loop();

        loop.setLine("DUP +");

        assertEquals("DUP +", loop.line);
        assertEquals("DUP +", loop.getLine());
    }

    @Test
    void should_update_loop_pointer_when_set() {
        Loop loop = new Loop();

        loop.setLoopPointer(4);

        assertEquals(4, loop.loopPointer);
    }

    @Test
    void should_update_loop_limit_and_type_when_set() {
        Loop loop = new Loop();

        loop.setLoopCountLimit(3);
        loop.setLoopType("COUNTED");

        assertEquals(3, loop.loopCountLimit);
        assertEquals("COUNTED", loop.loopType);
    }

    @Test
    void should_increment_loop_count_when_incremented() {
        Loop loop = new Loop();

        loop.incrementLoopCount();
        loop.incrementLoopCount();

        assertEquals(2, loop.loopCount);
    }

    @Test
    void should_set_loop_count_when_setter_is_called() {
        Loop loop = new Loop();

        loop.setLoopCount(4);

        assertEquals(4, loop.loopCount);
    }

    @Test
    void should_report_limit_exceeded_when_count_reaches_or_exceeds_limit() {
        Loop loop = new Loop();
        loop.setLoopCountLimit(2);

        assertFalse(loop.loopsExceededLoopCountLimit());
        loop.incrementLoopCount();
        assertFalse(loop.loopsExceededLoopCountLimit());
        loop.incrementLoopCount();
        assertTrue(loop.loopsExceededLoopCountLimit());
        loop.incrementLoopCount();
        assertTrue(loop.loopsExceededLoopCountLimit());
    }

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
