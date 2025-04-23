import java.io.IOError;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class RobotTest {
    private void testMoveHomingRobot(Maze maze){
        Position pos = new Position(maze.getStart().getX(), maze.getStart().getY());
        Position prevpos;
        prevpos = pos;
        HomingRobot robot = new HomingRobot(maze);
        robot.move();
        pos = robot.getPosition();
        if(pos == prevpos){
            System.out.println("testMoveHomingRobot Failed!");
        }else{
            System.out.println("testMoveHomingRobot Passed!");
        }
    }

    private void testHasReachedGoalHomingRobot(Maze maze){
        HomingRobot robot = new HomingRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
        if(robot.hasReachedGoal()){
            System.out.println("testHasReachedGoalHomingRobot Passed!");
        }else{
            System.out.println("testHasReachedGoalHomingRobot Failed!");
        }
    }

    private void testGetPositionHomingRobot(Maze maze){
        HomingRobot robot = new HomingRobot(maze);
        Position pos = robot.getPosition();
        if(pos != null){
            System.out.println("testGetPositionHoming Robot Passed!");
        }else{
            System.out.println("testGetPositionHoming Robot Failed!");
        }
    }

    private void testMoveLeftHandRobot(Maze maze){
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
        if(pos == prevpos){
            System.out.println("testMoveLeftHandRobot Failed!");
        }else{
            System.out.println("testMoveLeftHandRobot Passed!");
        }
    }

    private void testHasReachedGoalLeftHandRobot(Maze maze){
         LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
         while(!robot.hasReachedGoal()){
             robot.move();
         }
         if(robot.hasReachedGoal()){
             System.out.println("testHasReachedGoalLeftHandRobot Passed!");
         }else{
             System.out.println("testHasReachedGoalLeftHandRobot Failed!");
         }
    }

    private void testGetPositionLeftHandRobot(Maze maze){
        LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
        Position pos;
        pos = robot.getPosition();
        if(pos != null){
            System.out.println("testGetPositionLeftHandRobot Passed!");
        }else{
            System.out.println("testGetPositionLeftHandRobot Failed!");
        }
    }

    private void testMoveRandomRobot(Maze maze){
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        Position prevpos = pos;
        robot.move();
        if(pos == prevpos){
            System.out.println("testMoveRandomRobot Failed!");
        }else{
            System.out.println("testMoveRandomRobot Passed!");
        }
    }

    private void testHasReachedGoalRandomRobot(Maze maze){
        RandomRobot robot = new RandomRobot(maze);
        while(!robot.hasReachedGoal()){
            robot.move();
        }
        if(robot.hasReachedGoal()){
            System.out.println("testHasReachedGoalRandomRobot Passed!");
        }else{
            System.out.println("testHasReachedGoalRandomRobot Failed!");
        }
    }

    private void testGetPositionRandomRobot(Maze maze){
        RandomRobot robot = new RandomRobot(maze);
        Position pos = robot.getPosition();
        if(pos != null){
            System.out.println("testGetPositionRandomRobot Passed!");
        }else{
            System.out.println("testGetPositionRandomRobot Failed!");
        }
    }

    private void testGetColumns(Scanner s){
        try {
            Maze maze = new Maze(s);
            int columns = 0;
            columns = maze.getNumColumns();
            if (columns != 0) {
                System.out.println("testGetColumns Passed!");
            } else {
                System.out.println("testGetColumns Failed!");
            }
        }catch(IOException e){
           System.out.println("testGetColumns Failed due to IOException: " + e.getMessage());
        }
    }
    private void testGetRows(Scanner s) {
        try {
            Maze maze = new Maze(s);
            int rows = 0;
            rows = maze.getNumRows();

            if (rows != 0) {
                System.out.println("testGetRows Passed!");
            } else {
                System.out.println("testGetRows Failed!");
            }
        } catch (IOException e) {
            System.out.println("testGetColumns Failed due to IOException: " + e.getMessage());
        }
    }

    private void testIsGoal(Scanner s){
        try{
            Maze maze = new Maze(s);
            LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
            while(!robot.hasReachedGoal()){
                robot.move();
            }
            Position pos = robot.getPosition();
            if(maze.isGoal(pos)){
                System.out.println("testIsGoal Passed!");
            }else{
                System.out.println("testIsGoal Failed!");
            }

        }catch(IOException e){
            System.out.println("testGetColumns Failed due to IOException: " + e.getMessage());
        }
    }

    private void testIsMovable(Scanner s){
        try{
            Maze maze = new Maze(s);
            LeftHandRuleRobot robot = new LeftHandRuleRobot(maze);
            Position pos = robot.getPosition();
            if(maze.isMovable(pos)){

            }
        }catch(IOException e){
            System.out.println("testGetColumns Failed due to IOException: " + e.getMessage());
        }
    }

}

