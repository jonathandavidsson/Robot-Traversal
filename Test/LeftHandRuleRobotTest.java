import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class LeftHandRuleRobotTest {
    Maze maze;
    void setup()throws IOException {
        String mazedata = "*S**********\n* *\n* ******** *\n*    *   * *\n*** **** * *\n*      *G  *\n************";
        Scanner s = new Scanner(mazedata);
        Maze maze = new Maze(s);
    }
    @Test
    void move() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
       assertEquals(pos, prevpos, "Roboten borde ha rört på sig.");
    }

    @Test
    void hasReachedGoal() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
       assertTrue(robot.hasReachedGoal(), "Funktionen borde returnera true");
    }

    @Test
    void getPosition() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
       assertNotNull(pos, "Funktionen borde ha returnerat en position.");
    }
}