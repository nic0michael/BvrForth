package za.co.bvr.forth.loopstack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class LoopStackTest {

    @Test
    void should_find_loop_without_changing_stack_when_id_matches() {
        LoopStack loopStack = new LoopStack();
        Loop firstLoop = new Loop();
        Loop matchingLoop = new Loop();
        Loop lastLoop = new Loop();
        loopStack.pushLoop(firstLoop);
        loopStack.pushLoop(matchingLoop);
        loopStack.pushLoop(lastLoop);

        Loop result = loopStack.searchBySubtaskId(matchingLoop.getLoopId());

        assertSame(matchingLoop, result);
        assertNull(loopStack.searchBySubtaskId("missing-id"));
        assertEquals(3, loopStack.size());
        assertSame(lastLoop, loopStack.popLoop());
        assertSame(matchingLoop, loopStack.popLoop());
        assertSame(firstLoop, loopStack.popLoop());
    }
}
