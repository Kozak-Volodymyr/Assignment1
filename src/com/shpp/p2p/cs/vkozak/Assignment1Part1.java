package com.shpp.p2p.cs.vkozak;

/**
 * Task 2.
 * Make columns after 4 moves - 1,5,9...
 * **/
public class Assignment1Part1 extends SuperKarel{
    @Override
    public void run() throws Exception {
        makeColumnAndReturnToStart();
        turnLeft();
        moveAndPutBeepersInOneLine();
    }

    /**
     * Makes column and return to start of column
     * **/
    private void makeColumnAndReturnToStart() throws Exception {
        while (frontIsClear()) {
            turnLeft();
            moveAndPutBeepersInOneLine();
            returnToStartOfColumn();
            moveToNextColumn();
        }
    }

    /**
     * Move to next column 4 steps
     * **/
    private void moveToNextColumn() throws Exception {
        for(int i=1;i<5;i++){
            move();
        }
    }

    /**
     * Return to start of column in which robot located
     * **/
    private void returnToStartOfColumn() throws Exception {
        turnAroundAndMoveUntilFrontIsNotClear();
        turnLeft();
    }

}
