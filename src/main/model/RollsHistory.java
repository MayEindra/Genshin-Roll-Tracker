package model;

import java.util.ArrayList;

// Represents a list of all the rolls done so far
public class RollsHistory {
    private ArrayList<Roll> rollsHistory;

    public ArrayList<Roll> getRollsHistoryList() {
        return this.rollsHistory;
    }

    // MODIFIES: this
    // EFFECTS: initialises RollsHistory as empty list of rolls
    public RollsHistory() {
        rollsHistory = new ArrayList<>();
    }

    // MODIFIES: RollsHistory
    // EFFECTS: Adds roll to the end of the list
    public void addRoll(Roll wish) {
        rollsHistory.add(wish);
    }

    // EFFECTS: returns an int that represents the number of total rolls done so far
    public int rollsSoFar() {
        return rollsHistory.size();
    }

    // REQUIRES: RollsHistory is not empty
    // EFFECTS: returns an int that represents the number of rolls since the last 5 star
    //          if there is no five star in history, return -1
    public int rollsSinceLast() {
        int numRollsCounted = 0;
        for (int i = rollsSoFar() - 1; i >= 0; i--) {
            if (rollsHistory.get(i).getRarity().equals(Rarity.fiveStar)) {
                return numRollsCounted;
            }
            numRollsCounted++;
        }
        return -1;
    }

    // EFFECTS: returns a double that represents the percent chance of getting a 5 star on the next roll
    public double chanceOfFiveStar() {
        if (rollsSinceLast() == -1) {
            if (rollsSoFar() < 76) {
                return 0.6;
            } else if (rollsSoFar() < 90) {
                return 32.40;
            } else {
                return 100;
            }
        } else if (rollsSinceLast() < 76) {
            return 0.6;
        } else if (rollsSinceLast() < 90) {
            return 32.40;
        } else {
            return 100;
        }
    }

    // REQUIRES: the list is not empty
    // MODIFIES: RollsHistory
    // EFFECTS: removes the Roll at the end of the list
    public void removeLatestRoll() {
        rollsHistory.remove(rollsHistory.size() - 1);
    }

    // REQUIRES: the list is not empty
    // MODIFIES: rollsHistory
    // EFFECTS: removes the Roll at the end of the list and returns it
    public Roll getNextRoll() {
        return rollsHistory.remove(rollsHistory.size() - 1);
    }

    // EFFECTS: true if the item has been obtained at least once, false otherwise
    public boolean isObtained(Roll wish) {
        boolean sameType;
        boolean sameName;
        boolean sameRarity;

        for (int i = rollsSoFar() - 1; i >= 0; i--) {

            sameName = rollsHistory.get(i).getName().equals(wish.getName());
            sameRarity = rollsHistory.get(i).getRarity().equals(wish.getRarity());
            sameType = rollsHistory.get(i).getType().equals(wish.getType());

            if (sameName && sameType && sameRarity) {
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        if (rollsHistory.isEmpty()) {
            return true;
        }
        return false;
    }
}