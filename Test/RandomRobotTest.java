import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class RandomRobotTest {
    Maze maze;
    @BeforeEach
    void setup()throws IOException {
        String mazedata = "*S***" +
                "\n* ***" +
                "\n*   *" +
                "\n***G*";
        Scanner s = new Scanner(mazedata);
        maze = new Maze(s);
    }

    @Test
    void move() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
        pos = robot.getPosition();
        assertNotEquals(pos, prevpos, "The robot should have moved.");
    }

    @Test
    void getPosition() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        assertNotNull(pos, "The function should have returned a position.");
    }

    @Test
    void hasReachedGoalTrue() {
        RandomRobot robot = new RandomRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
       assertTrue(robot.hasReachedGoal(), "The function should have returned true.");
    }

    @Test
    void hasReachedGoalFalse() {
        RandomRobot robot = new RandomRobot(maze);
        assertFalse(robot.hasReachedGoal(), "The function should have returned false.");
    }
}