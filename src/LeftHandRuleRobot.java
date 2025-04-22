import com.sun.source.util.DocSourcePositions;

import java.util.ArrayList;
import java.util.List;

public class LeftHandRuleRobot {
    private Position pos;
    private Maze maze;
    private Position prevpos;
    private Direction direction;

    public LeftHandRuleRobot(Maze m){
        this.pos = pos;
        this.maze = maze;
        this.prevpos = pos;
        this.direction = startDirection();
    }
    private enum Direction{
        north,south,west,east;
    }

    public void move(){
        rotateLeft();
        if(maze.isMovable(posForward(pos))){
          //Go forward
            return;
        }

        rotateRight();
        if(maze.isMovable(posForward(pos))){
            //Go forward
            return;
        }

        rotateRight();
        if(maze.isMovable(posForward(pos))){
            //Go forward
            return;
        }
    }
    private void goForward(Position pos){
        prevpos = pos;
        this.pos = posForward(pos);
    }
    
    private Direction startDirection(Position pos){
    }

    private Position rotateLeft(Position pos){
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
    private void rotateRight(Position pos){
          switch(direction){
              case north -> direction = Direction.east;
              case south -> direction = Direction.west;
              case east -> direction = Direction.south;
              case west -> direction = Direction.north;
          }
    }
    public boolean hasReachedGoal(Position pos){
        return maze.isGoal(pos);
    }
    public Position getPosition(){
        return this.pos;
    }
}
