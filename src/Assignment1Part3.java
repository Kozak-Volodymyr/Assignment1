public class Assignment1Part3 extends SuperKarel{
    public void run() throws Exception {
        putBeepersOver();
        returnToStart();
        takeBeepersFromBothEndsOfLine();
        while (beepersPresent()) {
            takeBeepersFromBothEnds();
        }
        putBeeper();
    }
    //take beepers from and of lines
    public void takeBeepersFromBothEndsOfLine() throws Exception {
        pickBeeperIfPresent();
        while (frontIsClear()) {
            move();
        }
        pickBeeperIfPresent();
        turnBack();
        if(frontIsClear()){move();}

    }
    //method used to find middlepoint of line
    public void takeBeepersFromBothEnds() throws Exception {
        if(beepersPresent()){
            pickBeeper();
        }
        move();
        while (beepersPresent()) {
            move();
        }
        turnBack();
        move();

    }
    //makes line of beepers to iterate over
    public void putBeepersOver() throws Exception {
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
        turnBack();
    }
}
