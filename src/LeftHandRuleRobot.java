import com.sun.source.util.DocSourcePositions;

import java.util.ArrayList;
import java.util.List;

/**
 * Course:
 * Classname: LeftHandRuleRobot
 * Description: This class is a Robot who can traverse a given maze. The robot will only move like a human
 * would in a dark maze. With its left hand on the wall at all times. That means the robot will only move to the
 * left while it can, then forward, then lastly to the right.
 *
 * @author Jonathan Davidsson, dv24jdn
 * @version v 1.0, 24/04/2025
 */
public class LeftHandRuleRobot implements Robot {
    private Position pos;
    private Maze maze;
    private Position prevpos;
    private Direction direction;

    public LeftHandRuleRobot(Maze maze){
        this.pos = maze.getStart();
        this.maze = maze;
        this.prevpos = pos;
        this.direction = Direction.south;
    }

    /**
     * Description: This will be the "datatype" used for the robot to keep track
     * of what direction it is currently facing.
     *
     */
    private enum Direction{
        north,south,west,east;
    }

    /**
     * Function: move
     * Description:
     *
     *
     */
    public void move(){
        rotateLeft();
        if(maze.isMovable(posForward(pos))){
            goForward(pos);
            return;
        }

        rotateRight();
        if(maze.isMovable(posForward(pos))){
            goForward(pos);
            return;
        }

        rotateRight();
        if(maze.isMovable(posForward(pos))){
            goForward(pos);
            return;
        }
    }
    private void goForward(Position pos){
        prevpos = pos;
        this.pos = posForward(pos);
    }


    private void rotateLeft(){
        switch(direction){
            case north -> direction = Direction.west;
            case south -> direction = Direction.east;
            case east -> direction = Direction.north;
            case west -> direction = Direction.south;
        }
    }
    private Position posForward(Position pos){
        return switch(direction){
            case north -> pos.getPosToNorth();
            case south -> pos.getPosToSouth();
            case west -> pos.getPosToWest();
            case east -> pos.getPosToEast();
        };
    }
    private void rotateRight(){
          switch(direction){
              case north -> direction = Direction.east;
              case south -> direction = Direction.west;
              case east -> direction = Direction.south;
              case west -> direction = Direction.north;
          }
    }
    public boolean hasReachedGoal(){
        return maze.isGoal(pos);
    }
    public Position getPosition(){
        return this.pos;
    }
}
