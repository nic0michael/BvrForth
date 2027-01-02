package za.co.bvr.forth.loopstack;

/**
 * Creates a loop and returns its current output.
 */
public class LoopProcessor {

    /**
     * Adds a loop to a new loop stack and returns its run result.
     *
     * @param line loop body line
     * @param loopCountLimit maximum loop count
     * @param loopType loop type
     * @return the result returned by {@link LoopStack#runLoop(String)}
     */
    public String processLine(String line, int loopCountLimit, String loopType) {
        LoopStack loopstack = new LoopStack();
        Loop loop = loopstack.addLoop(line, loopCountLimit, loopType);
        String loopId = loop.getLoopId();
        return loopstack.runLoop(loopId);
    }
}
