package persistence;

import model.Rarity;
import model.RollsHistory;
import model.Type;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            RollsHistory rh = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

//    @Test
//    void testReaderEmptyRollsHistory() {
//        JsonReader reader = new JsonReader("./data/testReaderEmptyRollHistory.json");
//        try {
//            RollsHistory rh = reader.read();
//            //assertEquals(0, rh.rollsSoFar());
//            assertTrue(rh.isEmpty());
//
//        } catch (IOException e) {
//            fail("Couldn't read from file");
//        }
//    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralRollHistory.json");
        try {
            RollsHistory rh = reader.read();
            //RollsHistory listOfRolls = rh;
            assertEquals(3, rh.rollsSoFar());
            checkRoll("Dori", Type.CHARACTER, Rarity.fourStar, rh.getNextRoll());
            checkRoll("Al Haitham", Type.CHARACTER, Rarity.fiveStar, rh.getNextRoll());
            checkRoll("Debate Club", Type.WEAPON, Rarity.threeStar, rh.getNextRoll());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
