import com.shpp.karel.*;
public class Assignment1Part1 extends KarelTheRobot{
    public void run() throws Exception {
        goToNewspaper();
        pickBeeper();
        returnToStart();
    }
    //Return to start position after picking newspaper
    private void returnToStart() throws Exception {
        turnLeft();
        turnLeft();
        while (frontIsClear()){
            move();
        }
        turnRight();
        move();
    }

    public void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    //go to pick newspaper
    public void goToNewspaper() throws Exception {
        turnRight();
        move();
        turnLeft();
        while (noBeepersPresent()){
            move();
        }

    }

}
