import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testEqualsSameValues() {
        Position pos1 = new Position(1,2);
        Position pos2 = new Position(1,2);
        assertTrue(pos1.equals(pos2));
    }

    @Test
    void testEqualsDifferentX() {
        Position pos1 = new Position(1,2);
        Position pos2 = new Position(2,2);
        assertFalse(pos1.equals(pos2));
    }

    @Test
    void testEqualsDifferentY() {
        Position pos1 = new Position(1, 2);
        Position pos2 = new Position(1, 3);
        assertFalse(pos1.equals(pos2));
    }

    @Test
    void testEqualsNull() {
        Position pos = new Position(1,2);
        assertFalse(pos.equals(null));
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
        Position pos = new Position(1,2);
        int expectedHash = 1 + 2 * 1000;
        assertEquals(expectedHash, pos.hashCode(), "The values should be equal!");
    }

    @Test
    void testToString() {
        Position pos = new Position(1, 2);
        String expectedString = "(1,2)";
        assertEquals(expectedString, pos.toString(), "It should be the same string!");
    }
}