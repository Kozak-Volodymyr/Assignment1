package com.shpp.p2p.cs.vkozak;

import com.shpp.karel.KarelTheRobot;

public class SuperKarel extends KarelTheRobot {
    public void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    public void turnBack() throws Exception {
        turnLeft();
        turnLeft();
    }

    public void pickBeeperIfPresent() throws Exception {
        if(beepersPresent()){
            pickBeeper();
        }
    }

    public void putBeeperIfNoPresent() throws Exception {
        if (noBeepersPresent()) {
            putBeeper();
        }
    }

    public void  turnAroundAndMoveUntilFrontIsNotClear() throws Exception {
        turnBack();
        while (frontIsClear()) {
            move();
        }
    }

    /**
     * Moves until front is clear and put beepers on the line if no beeper is present
     * **/
    public void moveAndPutBeepersInOneLine() throws Exception {
        while (frontIsClear()) {
            putBeeperIfNoPresent();
            move();
        }
        putBeeperIfNoPresent();

    }
}
