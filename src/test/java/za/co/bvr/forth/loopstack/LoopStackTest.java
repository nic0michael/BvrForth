package za.co.bvr.forth.loopstack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class LoopStackTest {

    @Test
    void should_create_and_push_loop_when_loop_state_is_added() {
        LoopStack loopStack = new LoopStack();

        Loop loop = loopStack.addLoop("DUP +", 4, "COUNTED");

        assertEquals("DUP +", loop.line);
        assertEquals(0, loop.loopPointer);
        assertEquals(4, loop.loopCountLimit);
        assertEquals("COUNTED", loop.loopType);
        assertNotNull(loop.getLoopId());
        assertSame(loop, loopStack.peek());
    }

    @Test
    void should_use_default_limit_when_added_loop_limit_is_less_than_one() {
        LoopStack loopStack = new LoopStack();

        Loop zeroLimitLoop = loopStack.addLoop("DUP", 0, "COUNTED");
        Loop negativeLimitLoop = loopStack.addLoop("DROP", -2, "COUNTED");

        assertEquals(5, zeroLimitLoop.loopCountLimit);
        assertEquals(5, negativeLimitLoop.loopCountLimit);
    }

    @Test
    void should_add_loop_and_return_it_when_loop_is_added() {
        LoopStack loopStack = new LoopStack();
        Loop loop = new Loop();

        Loop result = loopStack.addLoop(loop);

        assertSame(loop, result);
        assertEquals(1, loopStack.size());
        assertSame(loop, loopStack.peek());
    }

    @Test
    void should_find_loop_without_changing_stack_when_id_matches() {
        LoopStack loopStack = new LoopStack();
        Loop firstLoop = new Loop();
        Loop matchingLoop = new Loop();
        Loop lastLoop = new Loop();
        loopStack.addLoop(firstLoop);
        loopStack.addLoop(matchingLoop);
        loopStack.addLoop(lastLoop);

        Loop result = loopStack.searchBySubtaskId(matchingLoop.getLoopId());

        assertSame(matchingLoop, result);
        assertNull(loopStack.searchBySubtaskId("missing-id"));
        assertEquals(3, loopStack.size());
        assertSame(lastLoop, loopStack.popLoop());
        assertSame(matchingLoop, loopStack.popLoop());
        assertSame(firstLoop, loopStack.popLoop());
    }

    @Test
    void should_return_loop_line_when_run_loop_id_matches() {
        LoopStack loopStack = new LoopStack();
        Loop loop = loopStack.addLoop("DUP +", 3, "COUNTED");

        String result = loopStack.runLoop(loop.getLoopId());

        assertEquals("DUP +", result);
    }

    @Test
    void should_return_not_found_message_when_run_loop_id_is_missing() {
        LoopStack loopStack = new LoopStack();

        String result = loopStack.runLoop("missing-id");

        assertEquals("No Loop Found", result);
    }
}
