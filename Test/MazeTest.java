import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MazeTest {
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
    void getNumColumns() {
        int columns = 0;
        columns = maze.getNumColumns();
        assertNotEquals(0, columns,  "The function should return an integer");
    }

    @Test
    void getNumRows() {
        int rows = 0;
        rows = maze.getNumRows();
        System.out.println("Rows: " + rows);
        assertNotEquals(0, rows, "The function should return an integer.");
    }

    @Test
    void isGoal() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        while(!robot.hasReachedGoal()){
            robot.move();
            pos = robot.getPosition();
        }
        assertTrue(maze.isGoal(pos), "The function should return true.");
    }

    @Test
    void isGoalFalse(){
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        assertFalse(maze.isGoal(pos), "The function should return false");
    }

    @Test
    void isMovable() {
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        assertTrue(maze.isMovable(pos), "The robot should be able to move from its position.");
    }

    @Test
    void getStart() {
        Position start = new Position(1, 0);
        Position starttest = maze.getStart();
        assertEquals(start, starttest, "The Positions should be equal!");
    }

    @Test
    void distanceToClosestGoal() {
        Position pos1 = new Position(1, 0);
        Position pos2 = new Position(2, 2);
        int distance1 = maze.distanceToClosestGoal(pos1);
        int distance2 = maze.distanceToClosestGoal(pos2);
        assertTrue(distance2 < distance1, "Distance 2 should be shorter!");
    }
}