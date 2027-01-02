package za.co.bvr.forth.loopstack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Holds the state of one loop execution.
 */
public class Loop {
    public String line;
    public int loopPointer;
    public int loopCount;
    public int loopCountLimit;
    public String loopType;
    private String loopId;
    private final List<Loop> childLoops = new ArrayList<>();

    /**
     * Creates a loop with a generated identifier.
     */
    public Loop() {
        setLoopId();
        setLoopCountLimit(5);
    }

    /**
     * Creates a loop with the supplied state and a generated identifier.
     *
     * @param line loop body line
     * @param loopPointer current pointer within the loop body
     * @param loopCountLimit maximum loop count
     * @param loopType loop type
     */
    public Loop(String line, int loopPointer, int loopCountLimit, String loopType) {
        this.line = line;
        this.loopPointer = loopPointer;
        setLoopCount(0);
        this.loopCountLimit = loopCountLimit;
        this.loopType = loopType;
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

    /**
     * Sets the maximum loop count.
     *
     * @param loopCountLimit maximum loop count
     */
    public void setLoopCountLimit(int loopCountLimit) {
        this.loopCountLimit = loopCountLimit;
    }

    /**
     * Sets this loop's current pointer.
     *
     * @param loopPointer current pointer within the loop body
     */
    public void setLoopPointer(int loopPointer) {
        this.loopPointer = loopPointer;
    }

    /**
     * Returns this loop's body line.
     *
     * @return the loop body line
     */
    public String getLine() {
        return line;
    }

    /**
     * Sets this loop's body line.
     *
     * @param line loop body line
     */
    public void setLine(String line) {
        this.line = line;
    }

    /**
     * Sets this loop's type.
     *
     * @param loopType loop type
     */
    public void setLoopType(String loopType) {
        this.loopType = loopType;
    }

    /**
     * Adds a child loop to this loop.
     *
     * @param childLoop child loop to add
     */
    public void addChildLoop(Loop childLoop) {
        childLoops.add(childLoop);
    }

    /**
     * Returns this loop's child loops.
     *
     * @return an unmodifiable list of child loops
     */
    public List<Loop> getChildLoops() {
        return Collections.unmodifiableList(childLoops);
    }

    /**
     * Increments this loop's execution count by one.
     */
    public void incrementLoopCount() {
        loopCount++;
    }

    /**
     * Sets this loop's current count.
     *
     * @param loopCount current loop count
     */
    public void setLoopCount(int loopCount) {
        this.loopCount = loopCount;
    }

    /**
     * Checks whether the loop count has reached its limit.
     *
     * @return {@code true} when the loop count is equal to or greater than its limit
     */
    public boolean loopsExceededLoopCountLimit() {
        return loopCount >= loopCountLimit;
    }
}
