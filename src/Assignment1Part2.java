public class Assignment1Part2 extends SuperKarel{
    public void run() throws Exception {
        makeColumnAndReturnToStart();
        turnLeft();
        moveInOneLine();
    }
    //make column, return to start and stay in start position
    public void makeColumnAndReturnToStart() throws Exception {
        while (frontIsClear()) {
            turnLeft();
            moveInOneLine();
            returnToStart();
            jumpOver();
        }
    }

    private void jumpOver() throws Exception {
        move();
        move();
        move();
        move();
    }

    //move to the end of column and put beepers
    public void moveInOneLine() throws Exception {
        while (frontIsClear()) {
            if(noBeepersPresent()){
                putBeeper();
            }
            move();
        }
        if(noBeepersPresent()){
            putBeeper();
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
