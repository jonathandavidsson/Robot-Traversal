import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MazeTest {
    Maze maze;
    void setup()throws IOException {
        String mazedata = "*S**********\n* *\n* ******** *\n*    *   * *\n*** **** * *\n*      *G  *\n************";
        Scanner s = new Scanner(mazedata);
        Maze maze = new Maze(s);
    }

    @Test
    void getNumColumns() {
        int columns = 0;
        columns = maze.getNumColumns();
        assertNotEquals(0, columns,  "The function should return an integer");
    }

    @Test
    void getNumRows() {
        int rows = 0;
        rows = maze.getNumRows();
        assertNotEquals(0, rows, "The function should return an integer.");
    }

    @Test
    void isGoal() {
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos = new Position(maze.getStart().getX(), maze.getStart().getY());
        while(!maze.isGoal(pos)){
            robot.move();
            pos = robot.getPosition();
        }
        assertTrue(maze.isGoal(pos), "The function should return true.");
    }

    @Test
    void isMovable() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        assertTrue(maze.isMovable(pos), "The robot should be able to move from its position.");
    }

    @Test
    void getStart() {
        char start = 'S';
        //Hur gör man denna?
    }

    @Test
    void distanceToClosestGoal() {
        //Hur?
    }
}