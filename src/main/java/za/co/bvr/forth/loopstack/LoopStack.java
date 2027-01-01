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
    public Loop pushLoop(Loop loop) {
        return super.push(loop);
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
}
