package ui;

import java.util.Scanner;

import model.Rarity;
import model.RollsHistory;
import model.Type;
import model.Roll;


// Rolls Tracker application which will allow the user to keep track of the rolls done so far
public class RollsTrackerApp {
    private Scanner input;
    private RollsHistory history;


    //Effects: Run the Rolls Tracker Application
    public RollsTrackerApp() {
        history = new RollsHistory();
        input = new Scanner(System.in);
        input.useDelimiter("\n");
        this.runRollsTrackerApp();
    }

    // Gotten from TellerApp
    //Modifies: this
    //Effects:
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
    //Effects: Displays the menu of options to the user
    public void displayMenu() {
        System.out.println("Please select from:");
        System.out.println("\ta -> add a roll");
        System.out.println("\tp -> print your roll history");
        System.out.println("\to --> view if a roll is obtained");
        System.out.println("\tr ->  remove the latest roll");
        System.out.println("\ts --> view statistics");
        System.out.println("\tq -> quit");
    }

    // Gotten from TellerApp
    // MODIFIES: this
    // EFFECTS: processes user input
    public void processUserInput(String command) {
        if (command.equals("a")) {
            doAddRoll();
        } else if (command.equals("p")) {
            doPrintRolls();
        } else if (command.equals("o")) {
            doCheckObtained();
        } else if (command.equals("r")) {
            doRemoveRoll();
        } else if (command.equals("s")) {
            doStatistics();
        } else {
            System.out.println("Invalid Selection");
        }
    }

    //Modifies: this
    //Effects: Takes user input and adds a roll to the roll history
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
        System.out.print("Please write in all caps (CHARACTER or WEAPON)\n" + "Enter the type of item: ");
        Type tempType = Type.valueOf(input.next());

        Roll tempRoll = new Roll(tempName,tempRarity,tempType);
        history.addRoll(tempRoll);
        System.out.println("Roll added to history\n");
    }

    //Modifies: this
    //Effects: Prints our user's roll history
    public void doPrintRolls() {
        for (Roll rolls: this.history.getUserRollList()) {
            System.out.println("Name: " + rolls.getName() + " |" + " Rarity: " + rolls.getRarity()
                    + " |" + " Type: " + rolls.getType());
        }
        System.out.println();
    }

    //Modifies: this
    //Effects: Takes user input checks if inputted item has been obtained before
    public void doCheckObtained() {
        System.out.println("Please type an integer (3, 4 or 5)");
        System.out.println("Enter the rarity of the item: ");
        Rarity tempRarity = nextRarity();

        System.out.print("Enter the name of the item: ");
        String tempName = input.next();

        System.out.print("Please write in all caps (CHARACTER or WEAPON)\n" + "Enter the type of item: ");
        Type tempType = Type.valueOf(input.next());

        Roll tempRoll = new Roll(tempName,tempRarity,tempType);
        if (history.isObtained(tempRoll)) {
            System.out.print("Item has been obtained at least once\n");
        } else {
            System.out.print("Item has not been obtained\n");
        }
    }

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



    //Modifies: this
    //Effects: Removes the latest roll from the roll history
    public void doRemoveRoll() {
        if (history.isEmpty()) {
            System.out.println("No rolls to remove\n");
        } else {
            history.removeLatestRoll();
            System.out.println("Latest roll has been removed from history\n");
        }
    }

    //Modifies: this
    //Effects: Prints out statistics using the rolls history
    public void doStatistics() {
        System.out.print("The number of rolls done so far: " + history.rollsSoFar() + "\n");
        System.out.print("Your chances of getting a five star on the next pull: " + history.chanceOfFiveStar() + "\n");
        if (history.rollsSinceLastFiveStar() == -1) {
            System.out.print("You have not obtained a single five star item yet\n");
        } else {
            System.out.print("The number of rolls done since the last five star item: "
                    + history.rollsSinceLastFiveStar() + "\n");
        }
    }

}
