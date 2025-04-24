
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/*
* Course:
* Classname: HomingRobot
* Description: This class is a robot which moves through a given maze and remembering every
* step it has taken. It won't step back on already stepped on paths unless absolutely necessary.
* If there are two possible moves for the robot it will take the path closest to the goal.
*
* @author Jonathan Davidsson, dv24jdn
* @version v 1.0 24/04/25
* */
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
    /*
    * Function: move()
    * Description: This function will move  the robot one space, it cooperates with getMovableNeighboursForward
    * to know which positions it can move to, then this function form that information chooses the most optimal
    * move for the robot.
    *
    * @param -
    * @return -
    * */
    public void move(){
        ArrayList<Position> movable = new ArrayList<>();
        movable = getMovableNeighboursForward();
        Position nextpos = null;
        for(int i = 0; i < movable.size(); i++){
            if(maze.isGoal(movable.get(i))){
                this.pos = movable.get(i);
            }
        }
        if(movable.isEmpty()){
            visited.add(pos);
        }else{
            int closest = Integer.MAX_VALUE;
            for(int i = 0; i < movable.size(); i++){
                if(maze.distanceToClosestGoal(movable.get(i)) < closest){
                    if(!visited.contains(movable.get(i))){
                        closest = maze.distanceToClosestGoal(movable.get(i));
                        nextpos = movable.get(i);
                    }
                }
            }
        }
       if(nextpos != null){
           stack.push(pos);
           prevpos = pos;
           pos = nextpos;
           visited.add(pos);
       } else if(!stack.empty()) {
           Position backtrack = stack.pop();
           prevpos = pos;
           pos = backtrack;
       }else{
           System.out.println("Error: Stack is empty");
       }

    }
    /*
    * Function: getNeighbours()
    * Description: This function
    *
    * */
    private ArrayList<Position> getNeighbours() {
        ArrayList<Position> neighbours = new ArrayList<>();
        neighbours.add(pos.getPosToNorth());
        neighbours.add(pos.getPosToSouth());
        neighbours.add(pos.getPosToEast());
        neighbours.add(pos.getPosToWest());
        return neighbours;
    }
    private ArrayList<Position> getMovableNeighboursForward() {
        ArrayList<Position> movable = new ArrayList<>();
        List<Position> neighbours = getNeighbours();
        for(Position p:neighbours) {
            if(maze.isMovable(p)&&!p.equals(prevpos))
                movable.add(p);
        }
        return movable;
    }


    public boolean hasReachedGoal(){
        return maze.isGoal(pos);
    }
    public Position getPosition(){
        return this.pos;
    }

}
