package za.co.bvr.forth.loopstack;

import java.util.Stack;

public class LoopStack extends Stack<Loop> {

    @Override
    public Loop push(Loop loop) {
        return super.push(loop);
    }

    @Override
    public Loop pop() {
        return super.pop();
    }

    public Loop pushLoop(Loop loop) {
        return push(loop);
    }

    public Loop popLoop() {
        return (Loop) pop();
    }
}
