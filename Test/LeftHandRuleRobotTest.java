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
                          "\n* ***" +
                          "\n*   *" +
                          "\n***G*";
        Scanner s = new Scanner(mazedata);
        maze = new Maze(s);
    }
    @Test
    void move() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
        pos = robot.getPosition();
       assertNotEquals(pos, prevpos, "Roboten borde ha rört på sig.");
    }

    @Test
    void hasReachedGoalTrue() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        int steps = 0;
        while(!robot.hasReachedGoal() && steps < 50){
            robot.move();
            steps++;
        }
       assertTrue(robot.hasReachedGoal(), "Funktionen borde returnera true");
    }

    @Test
    void hasReachedGoalFalse(){
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        assertFalse(robot.hasReachedGoal(), "The function should return false");
    }

    @Test
    void getPosition() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
       assertNotNull(pos, "Funktionen borde ha returnerat en position.");
    }
}