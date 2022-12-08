package main.gui;

import main.model.Computer;
import main.model.BoardState;
import main.model.Move;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.*;



public class BoardUI extends JFrame {
    private BoardState currentGame;
    private BoardController boardPanel;

    private JPanel gameControls;

    private JPanel playerPieceStatus;
    private JLabel statusLabel;
    private JLabel player1Pieces;
    private JLabel player2Pieces;
    private JTextArea player1Name;
    private JTextArea player2Name;
    private JButton newGameButton;
    private JButton homeButton;
    
    private boolean isComputer;

    private Computer solver;

    public BoardState getCurrentGame() {
        return currentGame;
    }

    public BoardController getBoardPanel() {
        return boardPanel;
    }

    public boolean isComputer() {
        return isComputer;
    }

    public void setComputer(boolean computer) {
        isComputer = computer;
    }

    public class MoveExecutor {
        private boolean terminate = false;

        // Terminate the existing game
        public synchronized void terminate() {
            this.terminate = true;
        }

        public  synchronized void makeComputerMove(){
            new Thread(new Runnable() {
                @Override
                public void run() {
                    Move move = solver.searchForBestMove();
                    try {
                        MoveExecutor.this.makeMove(move);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                }
            }).start();
        }
        // Function to moving the piece and determining if the game is over
        public synchronized void makeMove(Move move) throws InterruptedException {
            if (terminate) {
                return;
            }
            currentGame.makeMove(move);
            boardPanel.repaint();
            // Toggle the player
            currentGame.togglePlayer();

            // Check for the game status
            if (currentGame.hasCurrentPlayerLost()) {
                String winMessage;
                if (currentGame.getOtherPlayer() == 1){
                    winMessage = player2Name.getText() + " won!";
                } else {
                    winMessage = player1Name.getText() + " won!";
                }
                statusLabel.setText(winMessage);
            }

            else if (currentGame.getCurrentPlayer() == 1) {
                player1Pieces.setText(player1Name.getText() + " Pieces - (" +currentGame.getUnputPiecesOfOtherPlayer() + ")");
                
                // IF the opponent is computer 
                if(isComputer) {
                    statusLabel.setText(player2Name.getText()  + " Making move...");
                    makeComputerMove();
                }
                else {
                    statusLabel.setText(player2Name.getText()  + " move");
                }
            } else {
                player2Pieces.setText(player2Name.getText() + " Pieces - (" +currentGame.getUnputPiecesOfOtherPlayer() + ")");
                statusLabel.setText(player1Name.getText()  + " move");
                boardPanel.makeMove();
            }
        }


    }

    private MoveExecutor moveExecutor;

    public void startNewGame() {

        if (moveExecutor != null) {
            moveExecutor.terminate();
        }

        // Initializing the board initial state
        currentGame = new BoardState();

        // Move executor to execute the moves
        moveExecutor = new MoveExecutor();
        boardPanel.setBoard(currentGame, moveExecutor, isComputer);

        statusLabel.setText( player1Name.getText() + " Move");
        player1Pieces.setText(player1Name.getText() + " Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");
        player2Pieces.setText(player2Name.getText() + " Pieces - (" +currentGame.getUnputPiecesOfCurrentPlayer() + ")");

        if(isComputer) {
            solver = new Computer(currentGame, 15, 3000);
        }
        boardPanel.makeMove();
    }

    public BoardUI() {
        JPanel home = new JPanel();
        home.setLayout(null);

        JTextArea gameName = new JTextArea ("Nine Mens Morris Game");
        gameName.setVisible(true);
        gameName.setEditable(false);
        gameName.setBackground(Color.CYAN);
        gameName.setBounds(10, 10, 400, 20);
        home.add(gameName);

        JTextArea textarea = new JTextArea ("Game Rules:\n\n" +
                "The board consists of a grid with twenty-four intersections or points. \n" +
                "Each player has nine pieces, or \"men\", usually coloured black and white. \n" +
                "Players try to form 'mills'—three of their own men lined horizontally or \n" +
                "vertically—allowing a player to remove an opponent's man from the game. \n\n" +
                "A player wins by reducing the opponent to two pieces (where they could no \n" +
                "longer form mills and thus be unable to win), or by leaving them without a \n" +
                "legal move.\n" +
                "\n" +
                "The game proceeds in three phases:\n" +
                "\n" +
                "1. Placing men on vacant points\n" +
                "2. Moving men to adjacent points\n" +
                "3. Moving men to any vacant point when the player has been reduced to \nthree men");
        textarea.setVisible(true);
        textarea.setEditable(false);
        textarea.setBackground(Color.GRAY);
        textarea.setBounds(10, 50, 500, 400);
        home.add(textarea);

        JLabel playGameLabel = new JLabel("Play game");
        playGameLabel.setVisible(true);
        playGameLabel.setFont(new Font("Serif", Font.BOLD, 18));
        playGameLabel.setBounds(10, 470, 120, 60);
        home.add(playGameLabel);

        // Create the new game for HUMAN TO HUMAN
        JButton HtoHButton = new JButton("Human to Human");
        HtoHButton.setBounds(110,480,200,40);
        HtoHButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUI();
                HtoHButton.setVisible(false);
                home.setVisible(false);
            }
        });
        player2Name = new JTextArea("Player2");
        // Create the new game for HUMAN TO COMPUTER
        JButton HtoCButton = new JButton("Human to Computer");
        HtoCButton.setBounds(110,550,200,40);
        HtoCButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isComputer = true;
                player2Name = new JTextArea("Computer");
                loadUI();
                HtoCButton.setVisible(false);
                home.setVisible(false);
            }
        });
        player1Name = new JTextArea("Player1");
        player1Name.setVisible(true);
        player1Name.setBounds(340, 520, 90, 25);
        player1Name.setFont(new Font("Serif", Font.BOLD, 14));
        home.add(player1Name);

        JLabel vsLabel = new JLabel("VS");
        vsLabel.setVisible(true);
        vsLabel.setFont(new Font("Serif", Font.BOLD, 16));
        vsLabel.setBounds(445, 520, 20, 25);
        home.add(vsLabel);

        player2Name.setVisible(true);
        player2Name.setBounds(480, 520, 90, 25);
        player2Name.setFont(new Font("Serif", Font.BOLD, 14));
        home.add(player2Name);

        home.add(HtoHButton);
        home.add(HtoCButton);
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

        // Create the home button
        homeButton = new JButton("Home");
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for(Window window: JFrame.getWindows()){
                    window.dispose();
                }
                home();
            }
        });

        // Player moving status
        statusLabel = new JLabel("");

        homeButton.setBounds(10, 600, 20, 20);
        gameControls.add(homeButton);
        gameControls.add(newGameButton);
        gameControls.add(statusLabel);


        //Display status of remaining pieces
        playerPieceStatus = new JPanel();
        playerPieceStatus.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        player1Pieces = new JLabel(player1Name.getText() + " Pieces - (9)");
        player2Pieces = new JLabel(player2Name.getText() + " Pieces - (9)");

        playerPieceStatus.add(player1Pieces);
        playerPieceStatus.add(player2Pieces);


        add(boardPanel, BorderLayout.CENTER);
        add(playerPieceStatus, BorderLayout.NORTH);
        add(gameControls, BorderLayout.SOUTH);

        startNewGame();
    }

    public static void main(String[] args) {
        home();
    }

    private static void home(){
        // Creating the board visualization

        JFrame game = new BoardUI();

        game.setSize(600, 700);
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }
}
