
/**
 * Course:
 * Classname: LeftHandRuleRobot
 * Description: This class is a Robot who can traverse a given maze. The robot will only move like a human
 * would in a dark maze. With its left hand on the wall at all times. That means the robot will only move to the
 * left while it can, then forward, then lastly to the right.
 *
 * @author Jonathan Davidsson, dv24jdn
 * @version v 1.1, 14/08/2025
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
     * Description: This function moves the robot one position, it checks the direction of the robot
     * and with that checks if the which positions is movable and by the direction and movable positions
     * chooses the correct move by the robots rules.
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

        //If the robot hits a dead end
        rotateRight();
        if(maze.isMovable(posForward(pos))){
            goForward(pos);
        }
    }

    /**
     * Function: goForward
     * Description: This function will move the Robot to the given position.
     *
     * @param pos The position which the robot will move to.
     */
    private void goForward(Position pos){
        prevpos = pos;
        this.pos = posForward(pos);
    }

    /**
     * Function rotateLeft
     * Description: This function will rotate the robot to the left and change the
     * robots current direction.
     *
     */
    private void rotateLeft(){
        switch(direction){
            case north -> direction = Direction.west;
            case south -> direction = Direction.east;
            case east -> direction = Direction.north;
            case west -> direction = Direction.south;
        }
    }

    /**
     * Function: posForward
     * Description: This function will check what position is directly forward of the robots
     * current position.
     *
     * @param pos The position where the robot is currently standing.
     * @return This function will return the position currently infront of the robot.
     */
    private Position posForward(Position pos){
        return switch(direction){
            case north -> pos.getPosToNorth();
            case south -> pos.getPosToSouth();
            case west -> pos.getPosToWest();
            case east -> pos.getPosToEast();
        };
    }

    /**
     * Function: rotateRight
     * Description: This function will rotate the robot to the right and change the
     * robots current direction.
     *
     */
    private void rotateRight(){
          switch(direction){
              case north -> direction = Direction.east;
              case south -> direction = Direction.west;
              case east -> direction = Direction.south;
              case west -> direction = Direction.north;
          }
    }

    /**
     * Function: hasReachedGoal
     * Description: This function will check if the robot has reached the goal.
     *
     * @return This function returns a boolean, either true or false depending on if the robot has reached the goal or not.
     */
    public boolean hasReachedGoal(){
        return maze.isGoal(pos);
    }

    /**
     * Function: getPosition
     * Description: This function checks the current position of the robot.
     *
     * @return This function will return the position of there the robot is currently standing.
     */
    public Position getPosition(){
        return this.pos;
    }
}
