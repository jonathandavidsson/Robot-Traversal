import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class RandomRobotTest {
    Maze maze;
    void setup()throws IOException {
        String mazedata = "*S**********\n* *\n* ******** *\n*    *   * *\n*** **** * *\n*      *G  *\n************";
        Scanner s = new Scanner(mazedata);
        Maze maze = new Maze(s);
    }

    @Test
    void move() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
        assertEquals(pos, prevpos, "Roboten borde ha rört på sig.");
    }

    @Test
    void getPosition() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        assertNotNull(pos, "Funktionen borde returnera en position.");
    }

    @Test
    void hasReachedGoal() {
        RandomRobot robot = new RandomRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
       assertTrue(robot.hasReachedGoal(), "Roboten borde ha gått till mål.");
    }
}