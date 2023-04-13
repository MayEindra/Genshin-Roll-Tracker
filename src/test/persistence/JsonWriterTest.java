package persistence;

import model.Rarity;
import model.Roll;
import model.RollsHistory;
import model.Type;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class JsonWriterTest extends JsonTest{
    @Test
    void testWriterInvalidFile() {
        try {
            RollsHistory rh = new RollsHistory();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWorkroom() {
        try {
            RollsHistory rh = new RollsHistory();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyWorkroom.json");
            writer.open();
            writer.write(rh);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyWorkroom.json");
            rh = reader.read();
            assertEquals(0, rh.rollsSoFar());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            RollsHistory rh = new RollsHistory();
            rh.addRoll(new Roll("TTODS", Rarity.threeStar, Type.WEAPON));
            rh.addRoll(new Roll("Flute", Rarity.fourStar, Type.WEAPON));
            rh.addRoll(new Roll("Jean", Rarity.fiveStar, Type.CHARACTER));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralWorkroom.json");
            writer.open();
            writer.write(rh);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWorkroom.json");
            rh = reader.read();
            assertEquals(3, rh.rollsSoFar());
            checkRoll("Jean", Type.CHARACTER, Rarity.fiveStar, rh.getNextRoll());
            checkRoll("Flute", Type.WEAPON, Rarity.fourStar, rh.getNextRoll());
            checkRoll("TTODS", Type.WEAPON, Rarity.threeStar, rh.getNextRoll());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
