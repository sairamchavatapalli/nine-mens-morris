package main.gui;

import main.model.BoardState;
import main.model.Move;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;


public class BoardUI extends JFrame {
    private BoardState currentGame;
    private BoardController boardPanel;

    private JPanel gameControls;

    private JPanel playerPieceStatus;
    private JLabel statusLabel;
    private JLabel player1Pieces;
    private JLabel player2Pieces;
    private JButton newGameButton;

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

            if (currentGame.getCurrentPlayer() == 0) {
                player1Pieces.setText("Player 1 Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 2 won!");
                } else {
                    statusLabel.setText("Player 2 move");
                }
            } else {
                player2Pieces.setText("Player 2 Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 1 won!");
                } else {
                    statusLabel.setText("Player 1 move");
                }
            }

            // Toggle the player
            currentGame.togglePlayer();
        }

    }

    private MoveExecutor moveExecutor;

    private void startNewGame() {

        if (moveExecutor != null) {
            moveExecutor.terminate();
        }

        // Initializing the board initial state
        currentGame = new BoardState();

        // Move executor to execute the moves
        moveExecutor = new MoveExecutor();
        boardPanel.setBoard(currentGame, moveExecutor);

        statusLabel.setText("Player 1 Move");
        player1Pieces.setText("Player 1 Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");
        player2Pieces.setText("Player 2 Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");

        boardPanel.makeMove();
    }

    public BoardUI() {
        JPanel home = new JPanel();
        home.setLayout(null);

        // Create the new game
        JButton button = new JButton("Human to Human");
        button.setBounds(200,200,200,40);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUI();
                button.setVisible(false);
                home.setVisible(false);
            }
        });
        home.add(button);
        add(home);
    }

    public void loadUI() {

        // Initializing board controller
        boardPanel = new BoardController();

        gameControls = new JPanel();
        gameControls.setLayout(new FlowLayout());

        // Create the new game
        newGameButton = new JButton("New game");
        newGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewGame();
            }
        });

        // Player moving status
        statusLabel = new JLabel("");

        gameControls.add(newGameButton);
        gameControls.add(statusLabel);


        //Display status of remaining pieces
        playerPieceStatus = new JPanel();
        playerPieceStatus.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        player1Pieces = new JLabel("Player 1 Pieces - (9)");
        player2Pieces = new JLabel("Player 2 Pieces - (9)");

        playerPieceStatus.add(player1Pieces);
        playerPieceStatus.add(player2Pieces);


        add(boardPanel, BorderLayout.CENTER);
        add(playerPieceStatus, BorderLayout.NORTH);
        add(gameControls, BorderLayout.SOUTH);

        startNewGame();
    }

    public static void main(String[] args) {

        // Creating the board visualization
        JFrame game = new BoardUI();

        game.setSize(660, 700);
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }
}
