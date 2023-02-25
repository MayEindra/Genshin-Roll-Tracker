package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static model.Rarity.*;
import static model.Type.*;
import static org.junit.jupiter.api.Assertions.*;

class RollsHistoryTest {
    public RollsHistory historyOne;
    public RollsHistory historyTwo;
    public RollsHistory historyThree;
    public Roll rollOne;
    public Roll rollTwo;
    public Roll rollThree;
    public Roll rollFour;
    public Roll rollFive;
    public Roll rollSix;
    public Roll rollSeven;

    @BeforeEach
    void runBefore() {
        historyOne = new RollsHistory();
        historyTwo = new RollsHistory();
        historyThree = new RollsHistory();
        rollOne = new Roll("Harbinger of Dawn", threeStar, WEAPON);
        rollTwo = new Roll("Thrilling Tales of Dragon Slayers", threeStar, WEAPON);
        rollThree = new Roll("White Tassel", threeStar, WEAPON);
        rollFour = new Roll("Thoma", fourStar, CHARACTER);
        rollFive = new Roll("Sacrificial Sword", fourStar, WEAPON);
        rollSix = new Roll("Al Haitham", fiveStar, CHARACTER);
        rollSeven = new Roll("Skyward Spine", fiveStar, WEAPON);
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
        for (int i = 0; i < 76; i++) {
            historyOne.addRoll(new Roll("Jean", fourStar, CHARACTER));
        }
        assertEquals(0.6, historyOne.chanceOfFiveStar());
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
    }
}
