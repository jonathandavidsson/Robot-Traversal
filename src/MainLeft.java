import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class MainLeft {
    /**
     * Main method
     * @param args command line arguments. args[0] should be the path to the maze file
     */
    public static void main(String[] args) {
        try {

            // Maze setup
            Maze maze = new Maze(new Scanner(new File(args[0])));

            // Robot setup
            int stepCount = 0;
            LeftHandRuleRobot leftRobot = new LeftHandRuleRobot(maze);

            //Loop while robot has not found the goal symbol
            while (!leftRobot.hasReachedGoal(leftRobot.getPosition())) {
                leftRobot.move();
                System.out.println(leftRobot.getPosition());
                stepCount++;
            }

            System.out.println("Robot moved " + stepCount + " steps to reach Goal.");

        } catch (IOException e) {
            System.out.println("File could not be found/read");
        } catch (NoGoalException e) {
            System.out.println("Maze contained no goal");
        } catch (NoStartException e) {
            System.out.println("Maze contained no start");
        }

    }

}
