package ui;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


// Represents as the graphical user interface of the application
public class GUI extends JFrame implements ListSelectionListener,ActionListener {
    private RollsTrackerApp ui;

    private JFrame frame = new JFrame();
    private JMenuBar mb;
    private JMenu options;
    private JMenuItem addRoll;
    private JMenuItem printRoll;
    private JMenuItem saveData;
    private JMenuItem loadData;
    private JTextArea ta;
    private JTextField field;
    private JTextField fieldPrice;
    private JSplitPane bankInfoAndCurPanel;
    private JList bankMenuList;
    private JPanel currPanel;

    //Modifies: this
    //Effects: Set title of frame and give access to BankApp ui data
    public GUI(RollsTrackerApp ui) {
        super("Genshin Roll Tracking App");
        this.ui = ui;
    }

    //Modifies: this
    //Effects: Populate the welcome page for the GUI asking for username
    public void run() {
        addRoll = new JMenuItem("Add a roll");
        printRoll = new JMenuItem("Print your roll history");
        saveData = new JMenuItem("Save current rolls history");
        loadData = new JMenuItem("Load saved rolls history");
        addRoll.addActionListener(this);
        printRoll.addActionListener(this);
        saveData.addActionListener(this);
        loadData.addActionListener(this);
        mb = new JMenuBar();
        options = new JMenu("Actions");
        options.add(addRoll);
        options.add(printRoll);
        options.add(saveData);
        options.add(loadData);
        mb.add(options);
        // ta = new JTextArea();
        // ta.setBounds(5,5,360,320);
        frame.add(mb);
        // frame.add(ta);
        frame.setJMenuBar(mb);
        frame.setLayout(null);
        frame.setSize(400,400);
        frame.setVisible(true);
    }

    //Requires: designed JPanel
    //Modifies: this
    //Effects: add panel to the frame and format with appropriate size
    public void openFrame(JPanel panel) {
        // set up the frame and display it
        add(panel, BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(true);
    }


    @Override
    public void valueChanged(ListSelectionEvent e) {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addRoll) {
            doAddRoll();
        }
        if (e.getSource() == printRoll) {
            ta.paste();
        }
        if (e.getSource() == saveData) {
            ta.copy();
        }
        if (e.getSource() == loadData) {
            ta.selectAll();
        }
    }

    //Modifies: this.bank
    // Effects: Get user input from JText and display on bank info panel
    private void doAddRoll() {
        field = new JTextField(15);
        fieldPrice =  new JTextField(15);
        JLabel askForName = new JLabel("What is the name of the item?", SwingConstants.CENTER);
        JLabel askForRarity = new JLabel("What is the rarity of the item?", SwingConstants.CENTER);
        JLabel askForType = new JLabel("What is the type of item?", SwingConstants.CENTER);
        JButton button = new JButton("Done");


        currPanel.add(askForName);
        currPanel.add(askForRarity);
        currPanel.add(askForType);
        currPanel.add(field);
        currPanel.add(fieldPrice);
        currPanel.add(button);
        currPanel.setBorder(BorderFactory.createEmptyBorder(80,80,80,80));

        revalidate();
    }
}
