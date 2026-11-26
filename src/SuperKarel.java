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
}
