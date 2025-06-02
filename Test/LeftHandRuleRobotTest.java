import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class LeftHandRuleRobotTest {
    Maze maze;
    @BeforeEach
    void setup()throws IOException {
        String mazedata =   "*S***" +
                          "\n*  **" +
                          "\n*   *" +
                          "\n***G*";
        Scanner s = new Scanner(mazedata);
        maze = new Maze(s);
    }
    @Test
    void move() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        robot.move(); //Går ifrån start positionen.
        Position pos = robot.getPosition();
        Position expectedPos = pos.getPosToEast();
        robot.move();
        pos = robot.getPosition();
       assertEquals(pos, expectedPos, "The robot should have moved to the left.");
    }

    @Test
    void hasReachedGoalTrue() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        int steps = 0;
        while(!robot.hasReachedGoal() && steps < 50){
            robot.move();
            steps++;
        }
       assertTrue(robot.hasReachedGoal(), "The function should have returned true.");
    }

    @Test
    void hasReachedGoalFalse(){
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        assertFalse(robot.hasReachedGoal(), "The function should have returned false");
    }

    @Test
    void getPosition() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
       assertNotNull(pos, "The function should have returned a position.");
    }
}