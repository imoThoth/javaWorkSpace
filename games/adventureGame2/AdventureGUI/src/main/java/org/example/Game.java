package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game {

//    https://www.youtube.com/watch?v=AyB3LiF-XyA&list=PL_QPQmz5C6WUMB0xEMZosWbyQo_Kil0Fb&index=6
    
    JFrame adventureGameWindow;
    Container container;
    JPanel titleNamePanel, startButtonPanel, mainTextPanel, choiceButtonPanel, playerPanel;
    JLabel titleNameTextLabel, hpLabel, hpLabelNumber, weaponLabel, weaponLabelName;
    JTextArea mainTextArea;
    Font titleFont = new Font("Times New Roman", Font.PLAIN, 50 );
    Font normalFont = new Font("Times New Roman", Font.PLAIN, 30);
    JButton startButton, choice1, choice2, choice3, choice4;
    int playerHP;
    String weapon, position;
    TitleScreenHandler titleScreenHandler = new TitleScreenHandler();
    ChoiceHandler choiceHandler = new ChoiceHandler();

    public static void main(String[] args) {

        new Game();
    }

    /**
     * Starting point of programme
     */
    public Game(){

        //instantiate variable and create window
        adventureGameWindow = new JFrame();
        adventureGameWindow.setSize(800, 600);
        adventureGameWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //allows window to be closed
        adventureGameWindow.getContentPane().setBackground(Color.BLACK); //set background window
        adventureGameWindow.setLayout(null); //disable default layout and use custom layout

        container = adventureGameWindow.getContentPane();

        //create panel to display game title
        titleNamePanel = new JPanel();
        titleNamePanel.setBounds(100, 100, 600, 120); //x and y, represents where it begins
        titleNamePanel.setBackground(Color.BLACK); //set background title panel backgorund

        //create text label to place inside panel
        titleNameTextLabel = new JLabel("ADVENTURE ONE");
        titleNameTextLabel.setForeground(Color.WHITE);
        titleNameTextLabel.setFont(titleFont);

        //create panel for start button
        startButtonPanel = new JPanel();
        startButtonPanel.setBounds(300, 400, 200, 100);
        startButtonPanel.setBackground(Color.BLACK);

        //create button to place inside start panel
        startButton = new JButton("START");
        startButton.setBackground(Color.BLACK);
        startButton.setForeground(Color.RED);
        startButton.setFont(normalFont);
        startButton.setFocusPainted(false); //stops the display of the borderline around button

        startButton.addActionListener(titleScreenHandler);

        //add labels and button into panels
        titleNamePanel.add(titleNameTextLabel); //adds text label into name panel
        startButtonPanel.add(startButton);

        //add panels into containers
        container.add(titleNamePanel);
        container.add(startButtonPanel);

        //allows panels to be visible without having to resize windows
        adventureGameWindow.setVisible(true); //allows window to be visible on screen
    }

    public void createGameScreen(){
        //disables previous panels to show main screen panels
        titleNamePanel.setVisible(false);
        startButtonPanel.setVisible(false);
        adventureGameWindow.setVisible(false);

        mainTextPanel = new JPanel();
        mainTextPanel.setBounds(100, 100, 600, 250);
        mainTextPanel.setBackground(Color.BLACK);

        mainTextArea = new JTextArea(" ");
        mainTextArea.setBounds(100, 100, 600, 250);
        mainTextArea.setBackground(Color.BLACK);
        mainTextArea.setForeground(Color.WHITE);
        mainTextArea.setFont(normalFont);
        mainTextArea.setLineWrap(true); //Automatically wraps the text to not overflow

        choiceButtonPanel = new JPanel();
        choiceButtonPanel.setBounds(250, 350, 300, 150);
        choiceButtonPanel.setBackground(Color.BLUE);
        choiceButtonPanel.setLayout(new GridLayout(4, 1)); //changes layout to a grid

        choice1 = new JButton("Choice 1");
        choice1.setBackground(Color.BLACK);
        choice1.setForeground(Color.WHITE);
        choice1.setFont(normalFont);
        choice1.setBounds(100, 100, 100, 100);
        choice1.setFocusPainted(false);
        choice1.addActionListener(choiceHandler);
        choice1.setActionCommand("c1");
        choiceButtonPanel.add(choice1);

        choice2 = new JButton("Choice 2");
        choice2.setBackground(Color.BLACK);
        choice2.setForeground(Color.WHITE);
        choice2.setFont(normalFont);
        choice2.setBounds(100, 100, 100, 100);
        choice2.setFocusPainted(false);
        choice2.addActionListener(choiceHandler);
        choice2.setActionCommand("c2");
        choiceButtonPanel.add(choice2);

        choice3 = new JButton("Choice 3");
        choice3.setBackground(Color.BLACK);
        choice3.setForeground(Color.WHITE);
        choice3.setFont(normalFont);
        choice3.setBounds(100, 100, 100, 100);
        choice3.setFocusPainted(false);
        choice3.addActionListener(choiceHandler);
        choice3.setActionCommand("c3");
        choiceButtonPanel.add(choice3);

        choice4 = new JButton("Choice 4");
        choice4.setBackground(Color.BLACK);
        choice4.setForeground(Color.WHITE);
        choice4.setFont(normalFont);
        choice4.setBounds(100, 100, 100, 100);
        choice4.setFocusPainted(false);
        choice4.addActionListener(choiceHandler);
        choice4.setActionCommand("c4");
        choiceButtonPanel.add(choice4);

        //player panel now showing up without resize
        playerPanel = new JPanel();
        playerPanel.setBounds(100, 15, 650, 50);
        playerPanel.setBackground(Color.BLACK);
        playerPanel.setLayout(new GridLayout(1, 4));
        container.add(playerPanel);

        hpLabel = new JLabel("HP: ");
        hpLabel.setFont(normalFont);
        hpLabel.setForeground(Color.WHITE);
        playerPanel.add(hpLabel);

        hpLabelNumber = new JLabel();
        hpLabelNumber.setFont(normalFont);
        hpLabelNumber.setForeground(Color.WHITE);
        playerPanel.add(hpLabelNumber);

        weaponLabel = new JLabel("Weapon: ");
        weaponLabel.setFont(normalFont);
        weaponLabel.setForeground(Color.WHITE);
        playerPanel.add(weaponLabel);

        weaponLabelName = new JLabel();
        weaponLabelName.setFont(normalFont);
        weaponLabelName.setForeground(Color.WHITE);
        playerPanel.add(weaponLabelName);

        mainTextPanel.add(mainTextArea);
        container.add(mainTextPanel);
        container.add(choiceButtonPanel);
        adventureGameWindow.setVisible(true);

        playerSetUp();
    }

    public void playerSetUp(){
        playerHP = 100;
        weapon = "Rusty Sword";
        weaponLabelName.setText(weapon);
        hpLabelNumber.setText(String.valueOf(playerHP));

        townGate();
    }

    public void townGate(){
        position = "townGate";
        mainTextArea.setText(" You are at the Town Gate.\n A Guard is standing in front off you. \n What Do You Do?");

        choice1.setText("Talk To Guard");
        choice2.setText("Attack Guard");
        choice3.setText("Leave");
        choice4.setText("...");
    }

    public void talkGuard(){
        position = "talkGuard";
        mainTextArea.setText("Guard: Hello Stranger,\nI have never seen your face before\nSorry, We do not let Strangers in Town");

        choice1.setText("Return To Gate");
        choice2.setText("Attack Guard");
        choice3.setText("");
        choice4.setText("...");
    }

    public void attackGuard(){
        position = "attackingGuard";
        mainTextArea.setText("\nFight Mode - You attack the guard and deal 0 damage\n Guard has banned you from TownsGate");

        choice1.setText("Return To Gate");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }

    public class TitleScreenHandler implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            createGameScreen();
        }
    }

    public class ChoiceHandler implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            String playerChoice = e.getActionCommand();

            switch(position){
               case "townGate":
                   switch(playerChoice){
                       case "c1": talkGuard();
                       case "c2": attackGuard();
                       break;
                   }
                   break;
                case "talkGuard":
                    switch (playerChoice){
                        case "c1": townGate();
                        case "c2": attackGuard();
                        break;
                    }
                    break;
                case "attackingGuard":
                    switch (playerChoice){
                        case "c1": townGate();
                        break;
                    }
                    break;
            }
        }
    }
}