package main.gui;

import main.model.BoardState;
import main.model.Computer;
import main.model.Move;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class BoardUI extends JFrame {
    private BoardState currentGame;
    private BoardController boardPanel;
    private JPanel controls;
    private JLabel statusLabel;
    private JButton newGameButton;

    private boolean isComputer;

    private Computer solver;

    public class MoveExecutor {
        private boolean terminate = false;

        // Terminate the existing game
        public synchronized void terminate() {
            this.terminate = true;
        }

        // Function to moving the piece and determining if the game is over
        public synchronized void makeMove(Move move) {
            if (terminate) {
                return;
            }

            currentGame.makeMove(move);
            boardPanel.repaint();

            if (currentGame.getCurrentPlayer() == 1) {
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 1 won!");
                } else {
                    // If opponent is computer. MinMax finds and place the piece on the board
                    if(isComputer) {
                        statusLabel.setText("Making move...");

                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                Move move = solver.searchForBestMove();
                                MoveExecutor.this.makeMove(move);
                            }
                        }).start();
                    }
                    else {
                        statusLabel.setText("Player 2 move");
                    }
                }
            } else {
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 2 won!");
                } else {
                    statusLabel.setText("Player 1 move");
                    boardPanel.makeMove();
                }
            }
        }

    }

    private MoveExecutor moveExecutor;

    private void startNewGame() {

        if (moveExecutor != null) {
            moveExecutor.terminate();
        }

        // Initializg the board initial state
        currentGame = new BoardState();

        // Move executor to execute the moves
        moveExecutor = new MoveExecutor();
        boardPanel.setBoard(currentGame, moveExecutor, isComputer);
        statusLabel.setText("Player 1 Move");
        if(isComputer) {
            solver = new Computer(currentGame, 15, 3000);
        }
        boardPanel.makeMove();
    }

    public BoardUI() {
        JPanel con = new JPanel();
        con.setLayout(null);

        // Create the new game
        JButton humanToHuman = new JButton("Human to Human");
        humanToHuman.setBounds(200,200,200,40);

        JButton humanToComputer = new JButton("Human to Computer");
        humanToComputer.setBounds(200,250,200,40);

        // Trigger and set the human to human functionality
        humanToHuman.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isComputer = false;
                loadUI();
                // Hide the current panel and buttons
                humanToHuman.setVisible(false);
                humanToComputer.setVisible(false);
                con.setVisible(false);
            }
        });

        humanToComputer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isComputer = true;
                loadUI();
                // Hide the current panel and buttons
                humanToComputer.setVisible(false);
                humanToHuman.setVisible(false);
                con.setVisible(false);
            }
        });
        con.add(humanToHuman);
        con.add(humanToComputer);
        add(con);
    }

    // Create the board visualization
    public void loadUI() {

        // Initializing board controller
        boardPanel = new BoardController();

        add(boardPanel, BorderLayout.CENTER);

        controls = new JPanel();
        controls.setLayout(new FlowLayout());

        // Create the new game
        newGameButton = new JButton("New game");
        newGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewGame();
            }
        });
        controls.add(newGameButton);

        statusLabel = new JLabel("");
        controls.add(statusLabel);

        add(controls, BorderLayout.SOUTH);

        startNewGame();
    }

    public static void main(String[] args) {

        // Creating the board visualization
        JFrame game = new BoardUI();

        game.setSize(600, 700);
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }
}
