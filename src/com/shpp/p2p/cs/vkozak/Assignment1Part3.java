package com.shpp.p2p.cs.vkozak;

/**
 * Task 3:Make chessboard
 **/
public class Assignment1Part3 extends SuperKarel {
    @Override
    public void run() throws Exception {
        putBeeper();
        checkIfWorldIsOneLineHigh();
        while (frontIsClear()) {
            makeColumnForChessboard();
            makeTurnToNorth();
            checkAndMoveDirection();

        }
    }

    /**
     * Checks if world is only has dimension one line is horyzont and has diferent height (1x2..1x10...)
     **/
    private void checkIfWorldIsOneLineHigh() throws Exception {
        if (frontIsBlocked()) {
            turnLeft();
            makeColumnForChessboard();
        }
    }

    /**
     * pre:robot must be in end of line
     * Method, which turn robot to face North
     **/
    private void makeTurnToNorth() throws Exception {
        if (facingEast()) {
            turnLeft();
        } else {
            turnRight();
        }
    }

    /**
     * Check if front is clear and make neccessary move if last position contains beeper
     **/
    private void checkAndMoveDirection() throws Exception {
        if (frontIsClear()) {
            if (beepersPresent()) {
                move();
                checkRobotsPositionAndMakeHimTurnToExpectedSide();
                putBeeperIfNoPresent();
            } else {
                move();
                checkRobotsPositionAndMakeHimTurnToExpectedSide();
            }

        }
    }

    /**
     * Make robot to turn to neccesary side (right->right, left->left)
     **/
    private void checkRobotsPositionAndMakeHimTurnToExpectedSide() throws Exception {
        if (leftIsBlocked()) {
            turnRight();
        } else {
            turnLeft();
        }
    }

    /**
     * Make column of chessboard
     **/
    private void makeColumnForChessboard() throws Exception {
        putBeeperIfNoPresent();
        while (frontIsClear()) {
            move();
            if (frontIsClear()) {
                move();
                putBeeper();
            }

        }
    }
}
