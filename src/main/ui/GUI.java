package ui;

import model.Event;
import model.EventLog;
import model.Rarity;
import model.Roll;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;


// Represents as the graphical user interface of the application
public class GUI extends JFrame implements ListSelectionListener {
    private RollsTrackerApp ui;

    // The pieces of the panel
    private JSplitPane optionSplitPane;
    private JSplitPane mainAndPrint;
    private JList listOfOptions;
    private JPanel mainPanel;
    private final String[] options = {"Add Roll","Remove Roll","Save Rolls","Load Rolls"};
    private JTextField rarityField;
    private JTextField typeField;
    private JTextField nameField;
    private JTextField removeField;
    private JPanel printInfo;

    // All the action listeners
    ActionListener addRollListener = null;
    ActionListener removeRollListener = null;

    // All the labels for the print section
    private JLabel title;
    private JLabel subtitle;


    //Modifies: this
    //Effects: Set title of frame and give access to BankApp ui data
    public GUI(RollsTrackerApp ui) {
        super("Genshin Roll Tracking App");
        this.ui = ui;
    }

    protected void processWindowEvent(WindowEvent e) {
        super.processWindowEvent(e);
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            System.exit(0);
            printAllLog();
        }
    }

    //Modifies: this
    //Effects: Runs the ui by showing the appropriate list of options to users
    public void run() {
        listOfOptions = new JList(options);
        listOfOptions.addListSelectionListener(this);

        mainPanel =  new JPanel();
        mainPanel.setSize(new Dimension(800,600));
        mainPanel.setLayout(new GridLayout(0, 1));

        printInfo = new JPanel();
        printingPlayerInfo();

        mainAndPrint = new JSplitPane(JSplitPane.VERTICAL_SPLIT,mainPanel,new JScrollPane(printInfo));
        mainAndPrint.setDividerLocation(300);

        optionSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(listOfOptions), mainAndPrint);
        optionSplitPane.setDividerLocation(200);

        add(optionSplitPane);
        setMinimumSize(new Dimension(800,600));
        setVisible(true);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        addWindowListener(new java.awt.event.WindowAdapter() {
//            public void windowClosing(java.awt.event.WindowEvent e) {
//                System.exit(0);
//            }
//        });
        startAddRollListener();
    }

    //Modifies: this
    //Effects: prints out the list of rolls in a player's history
    private void printingPlayerInfo() {
        title = new JLabel("Player's Roll History");
        subtitle = new JLabel("List of rolls: ");
        printInfo.setLayout(new GridLayout(0,1));
        printInfo.add(title);
        printInfo.add(new JLabel("------------------"));
        printInfo.add(subtitle);
        ui.doPrintRolls();
    }

    // Gotten from the internet
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            repaint();
            executeOption((String) listOfOptions.getSelectedValue());
        }
    }

    // Effects: Selects an option from the list of options
    public void executeOption(String options) {
        switch (options) {
            case "Add Roll" :
                doAddRoll();
                break;
            case "Remove Roll" :
                doRemoveRoll();
                break;
            case "Save Rolls" :
                doSaveRolls();
                break;
            case "Load Rolls" :
                doLoadRolls();
                break;
        }
    }

    //Effects: Sets up the roll when roll is added or removed
    public void startAddRollListener() {
        addRollListener = e -> {
            int tempInt = Integer.parseInt(rarityField.getText());
            String tempString = typeField.getText();
            String tempName = nameField.getText();
            addRoll(tempInt, tempString, tempName);
        };

        removeRollListener = e -> {
            ui.getRollsHistory().removeLatestRoll();
            JLabel removeField = new JLabel("Latest roll removed", SwingConstants.CENTER);
            mainPanel.add(removeField);

            Component[] components = printInfo.getComponents();
            Component lastItem = components[components.length - 1];
            Component lastItem2 = components[components.length - 2];
            printInfo.remove(lastItem);
            printInfo.remove(lastItem2);
            revalidate();
        };
    }

    //Requires: valid rarity and type of item
    //Modifies: this
    //Effects: add a roll to the list
    private void addRoll(Integer tempInt, String tempString, String tempName) {
        Rarity tempRarity = null;
        model.Type tempType = null;
        if (tempInt == 3) {
            tempRarity = Rarity.threeStar;
        } else if (tempInt == 4) {
            tempRarity = Rarity.fourStar;
        } else if (tempInt == 5) {
            tempRarity = Rarity.fiveStar;
        } else {
            System.out.print("Invalid rarity\n");
        }

        if (Objects.equals(tempString, "c")) {
            tempType = model.Type.CHARACTER;
        } else if (Objects.equals(tempString, "w")) {
            tempType = model.Type.WEAPON;
        } else {
            System.out.print("Invalid Type\n");
        }

        Roll tempRoll = new Roll(tempName,tempRarity,tempType);
        ui.getRollsHistory().addRoll(tempRoll);
        System.out.println("Roll added to history\n");

        addRollInsidePanel();
    }

    private void addRollInsidePanel() {
        int size = ui.getRollsHistory().rollsSoFar();
        Roll rolls = ui.getRollsHistory().getUserRollList().get(size - 1);
        printInfo.add(new JLabel("Name: " + rolls.getName() + " |" + " Rarity: " + rolls.getRarity()
                + " |" + " Type: " + rolls.getType()));
        printInfo.add(new JLabel("   "));
        revalidate();
    }


    //Effects: Retrieves the information from the user to add rolls
    private void doAddRoll() {
        JLabel askItemRarity
                = new JLabel("What is the rarity of the item? Please insert 3, 4 or 5 as the rarity",
                SwingConstants.CENTER);
        JLabel askItemType
                = new JLabel("What is the type of the item? Please insert c for Character and w for Weapon",
                SwingConstants.CENTER);
        JLabel askItemName = new JLabel("What is the name of the item?", SwingConstants.CENTER);
        JButton button = new JButton("Enter");

        rarityField = new JTextField(15);
        typeField =  new JTextField(15);
        nameField =  new JTextField(15);


        mainPanel.add(askItemName);
        mainPanel.add(nameField);
        mainPanel.add(askItemRarity);
        mainPanel.add(rarityField);
        mainPanel.add(askItemType);
        mainPanel.add(typeField);
        mainPanel.add(button);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(80,80,80,80));

        revalidate();
        button.addActionListener(addRollListener);
    }

    //Effects: Retrieves the information from the user to add rolls
    private void doRemoveRoll() {
        JButton button = new JButton("Remove");
        mainPanel.add(button);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(80,80,80,80));
        revalidate();
        button.addActionListener(removeRollListener);
    }

    //Effects: Saves the rolls done so far
    private void doSaveRolls() {
        try {
            ui.saveRollsHistory();
            BufferedImage savePic = ImageIO.read(new File("./data/saved.png"));
            Image saveImage = savePic.getScaledInstance(200, 200, Image.SCALE_DEFAULT);
            JLabel picture = new JLabel(new ImageIcon(saveImage));

            mainPanel.add(picture);
            mainPanel.setBackground(Color.decode("#0ce23e"));
            revalidate();

        } catch (IOException ex) {
            mainPanel.add(new JLabel("Unable to write to file"));
            mainPanel.setBackground(Color.decode("#ff2111"));
            revalidate();
        }
    }

    //Effects: Loads the previous history
    private void doLoadRolls() {
        try {
            ui.loadRollsHistory();
            BufferedImage savePic = ImageIO.read(new File("./data/load.png"));
            Image saveImage = savePic.getScaledInstance(200, 200, Image.SCALE_DEFAULT);
            JLabel picture = new JLabel(new ImageIcon(saveImage));

            mainPanel.add(picture);
            mainPanel.setBackground(Color.decode("#0ce23e"));
            for (Roll rolls : ui.getRollsHistory().getUserRollList()) {
                printInfo.add(new JLabel("Name: " + rolls.getName() + " |" + " Rarity: " + rolls.getRarity()
                        + " |" + " Type: " + rolls.getType()));
                printInfo.add(new JLabel("   "));
            }
            revalidate();
        } catch (IOException ex) {
            mainPanel.add(new JLabel("Unable to write to file"));
            mainPanel.setBackground(Color.decode("#ff2111"));
            revalidate();
        }
    }

    //Effects: Repaints the panel
    public void repaint() {
        mainPanel.removeAll();
        mainPanel.repaint();
    }


    // Effects: Print all event logs
    private void printAllLog() {
        for (Event next: EventLog.getInstance()) {
            System.out.println("\n" + next.toString());
        }
    }

}
