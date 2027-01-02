package za.co.bvr.forth.loopstack;

import java.util.UUID;

/**
 * Holds the state of one loop execution.
 */
public class Loop {
    public String loopData;
    public int loopPointer;
    public int loopCount;
    public int loopCountLimit;
    public String loopType;
    private String loopId;

    /**
     * Creates a loop with a generated identifier.
     */
    public Loop() {
        setLoopId();
    }

    /**
     * Returns this loop's identifier.
     *
     * @return the loop GUID
     */
    public String getLoopId() {
        return loopId;
    }

    /**
     * Generates and assigns a new GUID to this loop.
     */
    public void setLoopId() {
        loopId = UUID.randomUUID().toString();
    }
}
