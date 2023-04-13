package persistence;
import model.Rarity;
import model.RollsHistory;
import model.Roll;
import model.Type;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class JsonTest {
    protected void checkRoll(String itemName, Type itemType, Rarity itemRarity, Roll roll) {
        assertEquals(itemName, roll.getName());
        assertEquals(itemType, roll.getType());
        assertEquals(itemRarity, roll.getRarity());
    }
}
