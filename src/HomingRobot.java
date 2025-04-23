import java.awt.Robot;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class HomingRobot {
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
            stepBack(pos);
        }else{
            int closest = 100;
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

    private void stepBack(Position pos){
        temp = pos;
        this.pos = prevpos;
        prevpos = temp;
        stack.pop();
    }


}
