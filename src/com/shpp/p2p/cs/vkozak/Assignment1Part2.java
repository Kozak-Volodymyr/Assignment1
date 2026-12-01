package com.shpp.p2p.cs.vkozak;

/**
 * Task 2:find center of rectangle
 *
 **/
public class Assignment1Part2 extends SuperKarel {
    @Override
    public void run() throws Exception {
        moveAndPutBeepersInOneLine();
        takeBeepersFromBothEndsOfLine();
        while (beepersPresent()) {
            takeBeepersUntilCenterIsFounded();
        }
        putBeeper();
    }

    /**
     * pre:beepers must be present
     * Takes beepers from both ends of line
     *
     **/
    private void takeBeepersFromBothEndsOfLine() throws Exception {
        turnBack();
        pickBeeperIfPresent();
        while (frontIsClear()) {
            move();
        }
        pickBeeperIfPresent();
        turnBack();
        if (frontIsClear()) {
            move();
        }
    }

    /**
     * pre:must be enough space to move forward from last beeper
     * Moves and takes beepers from ends of line until center is founded
     **/
    private void takeBeepersUntilCenterIsFounded() throws Exception {
        pickBeeperIfPresent();
        move();
        while (beepersPresent()) {
            move();
        }
        turnBack();
        move();

    }
}

