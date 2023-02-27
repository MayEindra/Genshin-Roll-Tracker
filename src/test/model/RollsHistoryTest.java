package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static model.Rarity.*;
import static model.Type.*;
import static org.junit.jupiter.api.Assertions.*;

class RollsHistoryTest {
    public RollsHistory historyOne;
    public RollsHistory historyTwo;
    public RollsHistory historyThree;
    public RollsHistory historyFour;
    public RollsHistory historyFive;
    public RollsHistory historySix;
    public Roll rollOne;
    public Roll rollTwo;
    public Roll rollThree;
    public Roll rollFour;
    public Roll rollFive;
    public Roll rollSix;
    public Roll rollSeven;
    public Roll rollEight;
    public Roll rollNine;

    @BeforeEach
    void runBefore() {
        historyOne = new RollsHistory();
        historyTwo = new RollsHistory();
        historyThree = new RollsHistory();
        historyFour = new RollsHistory();
        historyFive = new RollsHistory();
        historySix = new RollsHistory();
        rollOne = new Roll("Harbinger of Dawn", threeStar, WEAPON);
        rollTwo = new Roll("Thrilling Tales of Dragon Slayers", threeStar, WEAPON);
        rollThree = new Roll("White Tassel", threeStar, WEAPON);
        rollFour = new Roll("Thoma", fourStar, CHARACTER);
        rollFive = new Roll("Sacrificial Sword", fourStar, WEAPON);
        rollSix = new Roll("Al Haitham", fiveStar, CHARACTER);
        rollSeven = new Roll("Skyward Spine", fiveStar, WEAPON);
        rollEight = new Roll("Skyward Spine", fourStar, WEAPON);
        rollNine = new Roll("Skyward Spine", fourStar, CHARACTER);
    }

    @Test
    void testAddRoll() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollTwo);
        historyOne.addRoll(rollSeven);
        assertEquals(rollSeven, historyOne.getNextRoll());
    }

    @Test
    void testRollsSoFar() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollTwo);
        historyOne.addRoll(rollSeven);
        assertEquals(3, historyOne.rollsSoFar());
    }

    @Test
    void testRollsSinceLast() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollSeven);
        historyOne.addRoll(rollSix);
        assertEquals(0, historyOne.rollsSinceLast());

        historyTwo.addRoll(rollOne);
        historyTwo.addRoll(rollTwo);
        historyTwo.addRoll(rollSeven);
        historyTwo.addRoll(rollTwo);
        historyTwo.addRoll(rollFour);
        historyTwo.addRoll(rollSix);
        historyTwo.addRoll(rollThree);
        historyTwo.addRoll(rollFour);
        assertEquals(2, historyTwo.rollsSinceLast());

        historyThree.addRoll(rollOne);
        historyThree.addRoll(rollTwo);
        historyThree.addRoll(rollFive);
        assertEquals(-1, historyThree.rollsSinceLast());
    }

    @Test
    void testChanceOfFiveStar() {
        for (int i = 0; i < 90; i++) {
            historyOne.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        historyOne.addRoll(rollSeven);
        assertEquals(0.6, historyOne.chanceOfFiveStar());

        for (int i = 0; i < 75; i++) {
            historyTwo.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        assertEquals(0.6, historyTwo.chanceOfFiveStar());

        for (int i = 0; i < 89; i++) {
            historyThree.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        assertEquals(32.40, historyThree.chanceOfFiveStar());

        for (int i = 0; i < 90; i++) {
            historyFour.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        assertEquals(100, historyFour.chanceOfFiveStar());

        for (int i = 0; i < 75; i++) {
            historyFive.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        historyFive.addRoll(rollSeven);
        for (int i = 0; i < 76; i++) {
            historyFive.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        assertEquals(32.40, historyFive.chanceOfFiveStar());

        historySix.addRoll(rollSeven);
        for (int i = 0; i < 90; i++) {
            historySix.addRoll(new Roll("Noelle", fourStar, CHARACTER));
        }
        assertEquals(100, historySix.chanceOfFiveStar());
    }

    @Test
    void testRemoveLatestRoll() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollTwo);
        historyOne.addRoll(rollFive);
        historyOne.addRoll(rollSeven);
        historyOne.removeLatestRoll();
        historyOne.removeLatestRoll();
        assertEquals(rollTwo, historyOne.getNextRoll());
    }

    @Test
    void testIsObtained() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollSeven);
        historyOne.addRoll(rollSix);
        assertTrue(historyOne.isObtained(rollSix));

        historyTwo.addRoll(rollOne);
        historyTwo.addRoll(rollTwo);
        historyTwo.addRoll(rollSeven);
        historyTwo.addRoll(rollTwo);
        historyTwo.addRoll(rollFour);
        assertTrue(historyTwo.isObtained(rollTwo));

        historyThree.addRoll(rollOne);
        historyThree.addRoll(rollTwo);
        historyThree.addRoll(rollSeven);
        assertFalse(historyThree.isObtained(rollFive));

        historyFour.addRoll(rollOne);
        historyFour.addRoll(rollSeven);
        historyFour.addRoll(rollSix);
        assertFalse(historyFour.isObtained(rollEight));
        assertFalse(historyFour.isObtained(rollNine));
    }

    @Test
    void testIsEmpty() {
        assertTrue(historyOne.isEmpty());

        historyOne.addRoll(rollSeven);
        assertFalse(historyOne.isEmpty());
    }

    @Test
    void testSetters() {
        rollSeven.setName("Different name");
        assertEquals("Different name", rollSeven.getName());
        rollSix.setRarity(fourStar);
        assertEquals(fourStar, rollSix.getRarity());
        rollFive.setType(CHARACTER);
        assertEquals(CHARACTER, rollFive.getType());
    }

    @Test
    void testGetRollsHistoryList() {
        historyOne.addRoll(rollOne);
        historyOne.addRoll(rollSeven);
        historyOne.addRoll(rollSix);

        RollsHistory arrayOne = new RollsHistory();
        arrayOne.addRoll(rollOne);
        arrayOne.addRoll(rollSeven);
        arrayOne.addRoll(rollSix);
        for (int i = 0; i < historyOne.rollsSoFar(); i++) {
            assertEquals(arrayOne.getRollsHistoryList().get(i),historyOne.getRollsHistoryList().get(i));
        }
    }
}
