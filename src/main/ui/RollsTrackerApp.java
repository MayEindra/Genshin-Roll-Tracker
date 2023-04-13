package ui;

import java.util.Objects;
import java.util.Scanner;

import model.Rarity;
import model.RollsHistory;
import model.Type;
import model.Roll;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// Rolls Tracker application which will allow the user to keep track of the rolls done so far
public class RollsTrackerApp {
    private static final String JSON_STORE = "./data/rollshistory.json";
    private final Scanner input;
    private RollsHistory rollsHistory;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private GUI gui;

    //EFFECTS: Run the Rolls Tracker Application
    public RollsTrackerApp() throws FileNotFoundException {
        rollsHistory = new RollsHistory();
        input = new Scanner(System.in);
        input.useDelimiter("\n");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        gui = new GUI(this);
        gui.run();
    }

    // Gotten from TellerApp
    //MODIFIES: this
    //EFFECTS: processes user input
    public void runRollsTrackerApp()  {
        boolean keepGoing = true;
        String command;

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processUserInput(command);
            }
        }

        System.out.println("\nThank you for using the Genshin Roll Tracking program! Goodbye!");
    }

    // Gotten from TellerApp
    // MODIFIES: this
    // EFFECTS: processes user input
    @SuppressWarnings({"checkstyle:MethodLength", "checkstyle:SuppressWarnings"})
    public void processUserInput(String command) {
        switch (command) {
            case "a":
                doAddRoll();
                break;
            case "p":
                doPrintRolls();
                break;
            case "o":
                doCheckObtained();
                break;
            case "r":
                doRemoveRoll();
                break;
            case "s":
                doStatistics();
                break;
            case "v":
                saveRollsHistory();
                break;
            case "l": 
                loadRollsHistory();
                break;
            default:
                System.out.println("Invalid Selection");
                break;
        }
    }

    // Gotten from TellerApp
    //EFFECTS: Displays the menu of options to the user
    public void displayMenu() {
        System.out.println("Please select from:");
        System.out.println("\ta --> add a roll");
        System.out.println("\tp --> print your roll history");
        System.out.println("\to --> view if a roll is obtained");
        System.out.println("\tr -->  remove the latest roll");
        System.out.println("\ts --> view statistics");
        System.out.println("\tv --> save current rolls history");
        System.out.println("\tl --> load saved rolls history");
        System.out.println("\tq -> quit");
    }

    //MODIFIES: this.history
    //EFFECTS: Takes user input and adds a roll to the roll history
    public void doAddRoll() {
        System.out.println("Please type an integer (3, 4 or 5)");
        System.out.println("Enter the rarity of the item: ");
        Rarity tempRarity = null;
        int userRarityInput = input.nextInt();

        if (userRarityInput == 3) {
            tempRarity = Rarity.threeStar;
        } else if (userRarityInput == 4) {
            tempRarity = Rarity.fourStar;
        } else if (userRarityInput == 5) {
            tempRarity = Rarity.fiveStar;
        } else {
            System.out.print("Invalid rarity\n");
            doAddRoll();
        }
        System.out.print("Enter the name of the item: ");
        String tempName = input.next();
        System.out.print("Please type a character (c for CHARACTER or w for WEAPON)\n" + "Enter the type of item: ");
        Type tempType = nextType1();

        Roll tempRoll = new Roll(tempName,tempRarity,tempType);
        rollsHistory.addRoll(tempRoll);
        System.out.println("Roll added to history\n");
    }

    //EFFECTS: returns a type corresponding to the inputted character (helper function)
    private Type nextType1() {
        Type tempType = null;
        String userTypeInput = input.next();
        if (Objects.equals(userTypeInput, "c")) {
            tempType = Type.CHARACTER;
        } else if (Objects.equals(userTypeInput, "w")) {
            tempType = Type.WEAPON;
        } else {
            System.out.print("Invalid Type\n");
            doAddRoll();
        }
        return tempType;
    }

    //EFFECTS: Prints the user's roll history
    public void doPrintRolls() {
        for (Roll rolls: this.rollsHistory.getUserRollList()) {
            System.out.println("Name: " + rolls.getName() + " |" + " Rarity: " + rolls.getRarity()
                    + " |" + " Type: " + rolls.getType());
        }
        System.out.println();
    }

    //EFFECTS: Takes user input checks if inputted item has been obtained before
    public void doCheckObtained() {
        System.out.println("Please type an integer (3, 4 or 5)");
        System.out.println("Enter the rarity of the item: ");
        Rarity tempRarity = nextRarity();

        System.out.print("Enter the name of the item: ");
        String tempName = input.next();

        System.out.print("Please type a character (c for CHARACTER or w for WEAPON)\n" + "Enter the type of item: ");
        Type tempType = nextType();

        Roll tempRoll = new Roll(tempName,tempRarity,tempType);
        if (rollsHistory.isObtained(tempRoll)) {
            System.out.print("Item has been obtained at least once\n");
        } else {
            System.out.print("Item has not been obtained\n");
        }
    }

    //EFFECTS: returns a rarity corresponding to the inputted integer
    private Rarity nextRarity() {
        Rarity tempRarity = null;
        int userRarityInput = input.nextInt();
        if (userRarityInput == 3) {
            tempRarity = Rarity.threeStar;
        } else if (userRarityInput == 4) {
            tempRarity = Rarity.fourStar;
        } else if (userRarityInput == 5) {
            tempRarity = Rarity.fiveStar;
        } else {
            System.out.print("Invalid rarity\n");
            doCheckObtained();
        }
        return tempRarity;
    }

    //EFFECTS: returns a type corresponding to the inputted character
    private Type nextType() {
        Type tempType = null;
        String userTypeInput = input.next();
        if (Objects.equals(userTypeInput, "c")) {
            tempType = Type.CHARACTER;
        } else if (Objects.equals(userTypeInput, "w")) {
            tempType = Type.WEAPON;
        } else {
            System.out.print("Invalid Type\n");
            doCheckObtained();
        }
        return tempType;
    }


    //MODIFIES: this
    //EFFECTS: Removes the latest roll from the roll history
    public void doRemoveRoll() {
        if (rollsHistory.isEmpty()) {
            System.out.println("No rolls to remove\n");
        } else {
            rollsHistory.removeLatestRoll();
            System.out.println("Latest roll has been removed from history\n");
        }
    }

    //EFFECTS: Prints out statistics using the rolls history
    public void doStatistics() {
        System.out.print("The number of rolls done so far: " + rollsHistory.rollsSoFar() + "\n");
        System.out.print("Your chances of getting a five star on the next pull: "
                + rollsHistory.chanceOfFiveStar() + "\n");
        if (rollsHistory.rollsSinceLastFiveStar() == -1) {
            System.out.print("You have not obtained a single five star item yet\n");
        } else {
            System.out.print("The number of rolls done since the last five star item: "
                    + rollsHistory.rollsSinceLastFiveStar() + "\n");
        }
    }

    // EFFECTS: saves the RollsHistory to file
    public void saveRollsHistory() {
        try {
            jsonWriter.open();
            jsonWriter.write(rollsHistory);
            jsonWriter.close();
            System.out.println("Saved current rolls history to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads RollsHistory from file
    public void loadRollsHistory() {
        try {
            rollsHistory = jsonReader.read();
            System.out.println("Loaded " + "previously saved rolls history " + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    public RollsHistory getRollsHistory() {
        return this.rollsHistory;
    }
}
