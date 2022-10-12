package gui;

import model.BoardState;
import model.Move;

import java.awt.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class BoardUI extends JFrame {
    private BoardState currentGame;
    private BoardController boardPanel;
    private JPanel controls;
    private JLabel statusLabel;

    public class MoveExecutor {
        public synchronized void makeMove(Move move) {
            currentGame.makeMove(move);
            boardPanel.repaint();

            if (currentGame.getCurrentPlayer() == 1) {
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 1 won!");
                } else {
                    statusLabel.setText("Player 2 move");
                }
            } else {
                if (currentGame.hasCurrentPlayerLost()) {
                    statusLabel.setText("Player 2 won!");
                } else {
                    statusLabel.setText("Player 1 move");
                }
            }
        }

    }

    private MoveExecutor moveExecutor;

    private void startNewGame() {
        currentGame = new BoardState();
        moveExecutor = new MoveExecutor();
        boardPanel.setBoard(currentGame, moveExecutor);
        statusLabel.setText("Player 1 Move");
        boardPanel.makeMove();
    }

    public BoardUI() {
        super("Nine Men's Morris");

        boardPanel = new BoardController();

        add(boardPanel, BorderLayout.CENTER);

        controls = new JPanel();
        controls.setLayout(new FlowLayout());

        statusLabel = new JLabel("");
        controls.add(statusLabel);

        add(controls, BorderLayout.SOUTH);

        startNewGame();
    }

    public static void main(String[] args) {
        JFrame game = new BoardUI();

        game.setSize(600, 700);
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }
}
