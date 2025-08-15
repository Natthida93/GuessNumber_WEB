package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.awt.event.*;

public class GuessNumberGUI extends JFrame {
    private int systemNo;
    private int limit_Attempt = 7;
    private boolean won = false;

    private JTextField guessField;
    private JTextArea outputArea;
    private JButton guessButton;


    public GuessNumberGUI(){
        // Game setup
        Random rn = new Random();
        systemNo = rn.nextInt(100) + 1;

        // Window setup
        setTitle("Guess the Number");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(0xffd1dc));



        // Title
        JLabel title = new JLabel("Guess the number between 1 and 100", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);
        title.setForeground(Color.WHITE);          // title text


        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        outputArea.setForeground(Color.BLUE);


        // Bottom panel for input
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Your Guess:"));
        guessField = new JTextField(5);
        bottomPanel.add(guessField);
        guessButton = new JButton("Guess");
        bottomPanel.add(guessButton);
        add(bottomPanel, BorderLayout.SOUTH);
        guessField.setForeground(Color.RED);

        // Guess button action
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                processGuess();
            }
        });


        // Guess button action
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                processGuess();
            }
        });

        // Enter key = guess
        guessField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                processGuess();
            }
        });
    }
    private void processGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            limit_Attempt--;

            if (guess == systemNo) {
                won = true;
                outputArea.append( "Correct! The number was " + systemNo + "\n");
                endGame();
            } else if (guess < systemNo) {
                outputArea.append("Too low!\n");
            } else {
                outputArea.append("Too high!\n");
            }

            if (Math.abs(systemNo - guess) <= 5 && guess != systemNo) {
                outputArea.append("🔥 You're very close!\n");
            }

            if (limit_Attempt <= 0 && !won) {
                outputArea.append("💀 Out of attempts! The number was " + systemNo + "\n");
                endGame();
            }

            guessField.setText("");
        } catch (NumberFormatException ex) {
            outputArea.append("❌ Please enter a valid number.\n");
        }
    }

    private void endGame() {
        guessField.setEnabled(false);
        guessButton.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GuessNumberGUI game = new GuessNumberGUI();
            game.setVisible(true);
        });

        }
}
