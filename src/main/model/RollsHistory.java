package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// Represents a list of all the rolls done so far
public class RollsHistory implements Writable {
    private ArrayList<Roll> userRollList;

    public ArrayList<Roll> getUserRollList() {
        return this.userRollList;
    }

    // MODIFIES: this
    // EFFECTS: initialises userRollList as empty list of rolls
    public RollsHistory() {
        userRollList = new ArrayList<>();
    }

    // MODIFIES: userRollList
    // EFFECTS: Adds roll to the end of the list
    public void addRoll(Roll wish) {
        userRollList.add(wish);
        EventLog.getInstance().logEvent(new Event(
                "A new roll, which the name of" + wish.getName() + "is added to the history"));
    }

    // EFFECTS: returns an int that represents the number of total rolls done so far
    public int rollsSoFar() {
        return userRollList.size();
    }

    // REQUIRES: userRollList is not empty
    // EFFECTS: returns an int that represents the number of rolls since the last 5 star
    //          if there is no five star in history, return -1
    public int rollsSinceLastFiveStar() {
        int numRollsCounted = 0;
        for (int i = rollsSoFar() - 1; i >= 0; i--) {
            if (userRollList.get(i).getRarity().equals(Rarity.fiveStar)) {
                return numRollsCounted;
            }
            numRollsCounted++;
        }
        return -1;
    }

    // EFFECTS: returns a double that represents the percent chance of getting a 5 star on the next roll
    public double chanceOfFiveStar() {
        if (rollsSinceLastFiveStar() == -1) {
            if (rollsSoFar() < 76) {
                return 0.6;
            } else if (rollsSoFar() < 90) {
                return 32.40;
            } else {
                return 100;
            }
        } else if (rollsSinceLastFiveStar() < 76) {
            return 0.6;
        } else if (rollsSinceLastFiveStar() < 90) {
            return 32.40;
        } else {
            return 100;
        }
    }

    // REQUIRES: the list is not empty
    // MODIFIES: userRollList
    // EFFECTS: removes the Roll at the end of the list
    public void removeLatestRoll() {
        userRollList.remove(userRollList.size() - 1);
        EventLog.getInstance().logEvent(new Event(
                "A new roll, which the name of" + this.getNextRoll().getName() + "is added to the history"));
    }

    // Gotten from lab 5
    // REQUIRES: the list is not empty
    // MODIFIES: userRollList
    // EFFECTS: removes the Roll at the end of the list and returns it
    public Roll getNextRoll() {
        return userRollList.remove(userRollList.size() - 1);
    }

    // EFFECTS: outputs true if the item has been obtained at least once, false otherwise
    public boolean isObtained(Roll wish) {
        boolean sameType;
        boolean sameName;
        boolean sameRarity;

        for (int i = rollsSoFar() - 1; i >= 0; i--) {

            sameName = userRollList.get(i).getName().equals(wish.getName());
            sameRarity = userRollList.get(i).getRarity().equals(wish.getRarity());
            sameType = userRollList.get(i).getType().equals(wish.getType());

            if (sameName && sameType && sameRarity) {
                return true;
            }
        }
        return false;
    }

    // Gotten from lab 5
    //EFFECTS: outputs true if the user roll list is empty, false otherwise
    public boolean isEmpty() {
        return this.userRollList.isEmpty();
    }

    @Override
    // Effects: Take class members and convert into JSON objects
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("userRollList", rollsHistoryToJson());
        return json;
    }

    // EFFECTS: returns userRollList in this RollsHistory as a JSON array
    private JSONArray rollsHistoryToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Roll roll: userRollList) {
            jsonArray.put(roll.toJson());
        }
        return jsonArray;
    }


}