package za.co.bvr.forth.loopstack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LoopProcessorTest {

    @Test
    void should_add_and_run_loop_when_line_is_processed() {
        LoopProcessor processor = new LoopProcessor();

        String result = processor.processLine("DUP +", 3, "COUNTED");

        assertEquals("DUP +", result);
    }
}
