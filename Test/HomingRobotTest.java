import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class HomingRobotTest {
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

    @org.junit.jupiter.api.Test
    void move() {
        Position pos = new Position(maze.getStart().getX(), maze.getStart().getY());
        Position prevpos;
        prevpos = pos;
        HomingRobot robot = new HomingRobot(maze);
        robot.move();
        pos = robot.getPosition();
       assertNotEquals(prevpos, pos, "The robots position should have been changed.");
    }

    @org.junit.jupiter.api.Test
    void hasReachedGoalTrue() {
        HomingRobot robot = new HomingRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
        assertTrue(robot.hasReachedGoal(), "This function should return true.");
    }

    @org.junit.jupiter.api.Test
    void hasReachedGoalFalse(){
        HomingRobot robot = new HomingRobot(maze);
        assertFalse(robot.hasReachedGoal(), "This function should return false");
    }

    @org.junit.jupiter.api.Test
    void getPosition() {
        HomingRobot robot = new HomingRobot(maze);
        Position pos = robot.getPosition();
        assertNotNull(pos, "The function should have returned a position");
    }
}