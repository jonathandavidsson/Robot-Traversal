import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testEquals() {

    }

    @Test
    void getX() {
        Position pos = new Position(1, 1);
        int x = pos.getX();
        assertEquals(1, x, "Värdet på x borde vara 1.");
    }

    @Test
    void getY() {
        Position pos = new Position(1, 1);
        int y = pos.getY();
        assertEquals(1, y, "Värdet på y borde vara 1.");
    }

    @Test
    void getPosToNorth() {
        Position pos = new Position(2, 2);
        Position northpos = pos.getPosToNorth();
        assertEquals(new Position(2, 2 - 1), northpos, "The function should have returned the position to the north.");
    }

    @Test
    void getPosToSouth() {
        Position pos = new Position(2, 2);
        Position southpos = pos.getPosToSouth();
        assertEquals(new Position(2, 2 + 1), southpos, "The function should have returned the position to the south." );
    }

    @Test
    void getPosToWest() {
        Position pos = new Position(2, 2);
        Position westpos = pos.getPosToWest();
        assertEquals(new Position(2 - 1, 2), westpos, "The function should have return the position to the west.");
    }

    @Test
    void getPosToEast() {
        Position pos = new Position(2, 2);
        Position eastpos = pos.getPosToEast();
        assertEquals(new Position(2 + 1, 2), eastpos, "The function should have returned the position to the east.");
    }

    @Test
    void testHashCode() {
        //Hur testar man detta?
    }

    @Test
    void testToString() {
        //Hur testar man detta
    }
}