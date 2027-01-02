package za.co.bvr.forth.loopstack;

import java.util.Stack;

/**
 * Stores loop state in last-in, first-out order.
 */
public class LoopStack extends Stack<Loop> {

    /**
     * Adds a loop to the top of the stack.
     *
     * @param loop loop state to store
     * @return the loop that was added
     */
    public Loop addLoop(Loop loop) {
        return super.push(loop);
    }

    /**
     * Creates a loop from its state and adds it to the top of the stack.
     *
     * @param line loop body line
     * @param loopCountLimit maximum loop count
     * @param loopType loop type
     * @return the loop that was created and added
     */
    public Loop addLoop(String line, int loopCountLimit, String loopType) {
        if (loopCountLimit < 1) {
            loopCountLimit = 5;
        }
        Loop loop = new Loop(line, 0, loopCountLimit, loopType);
        super.push(loop);
        return loop;
    }

    /**
     * Removes and returns the loop at the top of the stack.
     *
     * @return the loop removed from the stack
     * @throws java.util.EmptyStackException if the stack is empty
     */
    public Loop popLoop() {
        return super.pop();
    }

    /**
     * Finds a loop by its identifier without changing the stack.
     *
     * @param id identifier of the loop to find
     * @return the matching loop, or {@code null} if no loop has that identifier
     */
    public Loop searchBySubtaskId(String id) {
        for (Loop loop : this) {
            if (loop.getLoopId().equals(id)) {
                return loop;
            }
        }
        return null;
    }

    /**
     * Returns the body line for the loop with the given identifier.
     *
     * @param loopId identifier of the loop to run
     * @return the loop body line, or {@code "No Loop Found"} if no loop matches
     */
    public String runLoop(String loopId) {
        Loop loop = searchBySubtaskId(loopId);
        return loop == null ? "No Loop Found" : loop.getLine();
    }
}
