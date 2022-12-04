package test;

import main.gui.BoardUI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardUITest {

    @Test
    void testFirstPlayerMoveInNewGame() {
        //Test AC 1.1
        //Check if current player is 0 at start of game
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        assertEquals(0, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testTurnChange() throws InterruptedException {
        //Test AC 1.2
        //Check if player 2 gets turn after player1 turn completes
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        boardUI.getBoardPanel().performAction(0);
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testUnputPiecesAtStartOfGame() throws InterruptedException {
        //At start of each player's turn, they should have 9 unput pieces
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        assertEquals(9, boardUI.getCurrentGame().getUnputPiecesOfCurrentPlayer());
        boardUI.getBoardPanel().performAction(0);
        assertEquals(9, boardUI.getCurrentGame().getUnputPiecesOfCurrentPlayer());
    }

    @Test
    void testUnputPiecesAfterPlacing() throws InterruptedException {
        //At start of each player's turn, they should have 9 unput pieces
        //After placing a piece it should decrement by 1
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        int j = 9;
        for(int i =0; i<18; i = i + 2){
            boardUI.getBoardPanel().performAction(i);
            assertEquals(j, boardUI.getCurrentGame().getUnputPiecesOfCurrentPlayer());
            boardUI.getBoardPanel().performAction(i+1);
            j--;
        }
    }

    @Test
    void testGameResultWhen2PiecesLeft() throws InterruptedException {
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(10);
        boardUI.getBoardPanel().performAction(23);
        boardUI.getBoardPanel().performAction(10);
        boardUI.getBoardPanel().performAction(10);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(18);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(11);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(19);
        boardUI.getBoardPanel().performAction(19);
        boardUI.getBoardPanel().performAction(19);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(11);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(19);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(19);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(1);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(1);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(4);
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(1);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(1);
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(13);

        assertEquals(2, boardUI.getCurrentGame().getRemainingPiecesOfCurrentPlayer());
        assertEquals(true, boardUI.getCurrentGame().hasCurrentPlayerLost());
    }
}
