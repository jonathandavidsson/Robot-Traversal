import java.util.ArrayList;
import java.util.List;

public class HomingRobot {
    private Position pos;
    private Position prevpos;
    private Maze maze;
    private ArrayList<Position> visited;

    public HomingRobot(){
        this.pos = pos;
        this.prevpos = prevpos;
        this.maze = maze;
    }

    public void move(){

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
            if(maze.isMovable(p)&&!p.equals(previousPosition))
                movable.add(p);
        }
        return movable;
    }


    public boolean hasReachedGoal(Position pos){

    }
    public Position getPosition(){
        return this.pos;
    }


}
