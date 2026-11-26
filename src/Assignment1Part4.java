public class Assignment1Part4 extends SuperKarel{
    public void run() throws Exception {
        turnLeft();
        putBeeper();
        while (frontIsClear()) {
            makeColumnForChessboard();
            returnToStart();
            checkAndMoveDirection();

        }
    }
//check if front is clear and change move if last position contains beeper
    private void checkAndMoveDirection() throws Exception {
        if (frontIsClear()) {
            if (beepersPresent()) {
                moveWithOneLeep();
                move();
                putBeeperIfNoPresent();
            }else{
                moveWithOneLeep();
            }

        }
    }

    private void moveWithOneLeep() throws Exception {
        move();
        turnLeft();

    }
//cycle which populate line with beepers
    public void makeColumnForChessboard() throws Exception {
        putBeeperIfNoPresent();
        while (frontIsClear()) {
            move();
            if(frontIsClear()) {
                move();
                putBeeper();
            }
            
        }
    }
    public void returnToStart() throws Exception {
        turnBack();
        while (frontIsClear()) {
            move();
        }
        turnLeft();
    }
}
