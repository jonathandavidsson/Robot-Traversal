import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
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
        Position nextPos = null;
        HomingRobot robot = new HomingRobot(maze);
        Position pos = robot.getPosition();
        int closest = Integer.MAX_VALUE;
        ArrayList<Position> movable = robot.getMovableNeighboursForward();
        for(int i = 0; i < movable.size(); i++){
                if(maze.distanceToClosestGoal(movable.get(i)) < closest){
                    closest = maze.distanceToClosestGoal(movable.get(i));
                    nextPos = movable.get(i);
                }
        }
        robot.move();
        pos = robot.getPosition();
        assertEquals(pos, nextPos, "FLYYY");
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
    @org.junit.jupiter.api.Test
    void testIfRobotFollowsExpectedPath(){
        HomingRobot robot = new HomingRobot(maze);
        assertEquals(new Position(1,0), robot.getPosition(), "The positions should be equal!");

        robot.move();
        assertEquals(new Position(1,1), robot.getPosition(), "The positions should be equal!");

        robot.move();
        assertEquals(new Position(1,2), robot.getPosition(), "The positions should be equal!");

        robot.move();
        assertEquals(new Position(2,2), robot.getPosition(), "The positions should be equal!");

        robot.move();
        assertEquals(new Position(3, 2), robot.getPosition(), "The positions should be equal!");

        robot.move();
        assertEquals(new Position(3,3), robot.getPosition(), "The positions should be equal!");
        assertTrue(robot.hasReachedGoal(), "The robot should have reached the goal!");
    }
}