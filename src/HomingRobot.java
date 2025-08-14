import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Course:
 * Classname: HomingRobot
 * Description: This class is a robot which moves through a given maze and remembering every
 * step it has taken. It won't step back on already stepped on paths unless absolutely necessary.
 * If there are two possible moves for the robot it will take the path closest to the goal, this
 * is calculated with manhattan distance which is gathered in help of the "Maze" class in the program,
 * specifically from the distanceToClosestGoal(Position pos) method.
 *
 * @author Jonathan Davidsson, dv24jdn
 * @version v 1.1 14/08/2025
 */
public class HomingRobot implements Robot {
    private Position pos;
    private Position prevpos;
    private Maze maze;
    private Position temp;
    private ArrayList<Position> visited;
    private Stack<Position> stack = new Stack<>();

    public HomingRobot(Maze maze){
        this.pos = maze.getStart();
        this.prevpos = pos;
        this.maze = maze;
        this.visited = new ArrayList<>();
    }
    /**
     * Function: move()
     * Description: This function will move  the robot one space, it cooperates with getMovableNeighboursForward
     * to know which positions it can move to, then this function form that information chooses the most optimal
     * move for the robot.
     */
    public void move(){
        ArrayList<Position> movable = new ArrayList<>();
        movable = getMovableNeighboursForward();

        Position nextMove = moveToBestPosition(movable);
        if(nextMove != null){
            moveTo(nextMove);
        } else{
            backtrack();
        }

    }

    /**
     * Function: moveToBestPosition
     * Description: This function selects the best possible position to move to
     * from a list of movable positions. It chooses the unvisited position that is
     * closest to the goal.
     * @param movable A list of all positions that the robot can currently move to.
     * @return Returns the most optimal position for the robot to move to, or null if
     * no suitable position is found.
     */
    private Position moveToBestPosition(ArrayList<Position> movable){
        Position nextpos = null;
        int closest = Integer.MAX_VALUE;
        for(int i = 0; i < movable.size(); i++){
            if(!visited.contains(movable.get(i))){
                if(maze.distanceToClosestGoal(movable.get(i)) < closest){
                    closest = maze.distanceToClosestGoal(movable.get(i));
                    nextpos = movable.get(i);
                }
            }
        }
        return nextpos;
    }

    /**
     * Function: moveTo
     * Description: Updates the robot's position ro a given new position. It pushes
     * the current position onto a stack to allow for backtracking later if needed.
     * @param nextpos The position the robot will move to.
     */
    private void moveTo(Position nextpos){
        stack.push(pos);
        prevpos = pos;
        pos = nextpos;
        visited.add(pos);
    }

    /**
     * Function: backtrack
     * Description: Moves the robot one step backward by popping the last position
     * from the stack. Used when no forward movement is possible. If the stack is empty
     * an error message is printed.
     */
    private void backtrack(){
        if(!stack.empty()) {
            Position backtrack = stack.pop();
            prevpos = pos;
            pos = backtrack;
        }else{
            System.out.println("Error: Stack is empty");
        }
    }
    /**
     * Function: getNeighbours()
     * Description: This function will retrieve and return all the given positions neighbours, that being the positions to
     * the north, south, west and east.
     *
     * @param -
     * @return Returns an ArrayList of all the neighbours of the checked position.
     * */
    private ArrayList<Position> getNeighbours() {
        ArrayList<Position> neighbours = new ArrayList<>();
        neighbours.add(pos.getPosToNorth());
        neighbours.add(pos.getPosToSouth());
        neighbours.add(pos.getPosToEast());
        neighbours.add(pos.getPosToWest());
        return neighbours;
    }
    /**
     * Function: getMovableNeighbours()
     * Description: This function cooperates with the function getNeighbours, and checks teh ArrayList from the
     * function and checks all the positions to see which of them can be moved.
     *
     * @param -
     * @return This function will return an ArrayList of the movable positions.
     * */
    public ArrayList<Position> getMovableNeighboursForward() {
        ArrayList<Position> movable = new ArrayList<>();
        List<Position> neighbours = getNeighbours();
        for(Position p:neighbours) {
            if(maze.isMovable(p)&&!p.equals(prevpos))
                movable.add(p);
        }
        return movable;
    }

    /**
     * Function: hasReachedGoal
     * Description: This function will return true if the robot has reached the maze's goal or
     * false if it hasn't.
     *
     * @param -
     * @return Returns either true or false depending on if the robot reached the goal or not.
     * */
    public boolean hasReachedGoal(){
        return maze.isGoal(pos);
    }

    /**
     * Function: getPosition
     * Description: This function will return the position of the robot.
     *
     * @param -
     * @return This function will return the current position of the robot.
     */
    public Position getPosition(){
        return this.pos;
    }

}