package test;

import main.gui.BoardController;
import main.gui.BoardUI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardControllerComputerTest {

    @Test
    void testValidPlacing() throws InterruptedException {

        BoardUI boardUI = getBoardAfterAllUnputPieces();
        int j = 1;
        for(int i=0; i< 18; i = i + 2){
            assertEquals(1, boardUI.getCurrentGame().getPositionsStateArray()[i]);
            assertEquals(2, boardUI.getCurrentGame().getPositionsStateArray()[j]);
            j += 2;
        }
    }


    @Test
    void testClickOnCellLocation(){
        BoardUI boardUI = getNewGameBoard();
        assertEquals(-1, boardUI.getBoardPanel().findClickedOnPosition(60, 60));
    }

    @Test
    void testValidFlyingAPiece() throws InterruptedException {
        BoardUI boardUI = reduceBoardToLast3Piece();

        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(1);

        assertEquals(2, boardUI.getCurrentGame().getPositionsStateArray()[1]);
        assertEquals(0, boardUI.getCurrentGame().getPositionsStateArray()[21]);
    }

    @Test
    void testInvalidFlyingAPieceToOccupied() throws InterruptedException {
        BoardUI boardUI = reduceBoardToLast3Piece();
        //Making sure 17 and 21 has occupied player 2 position first
        assertEquals(2, boardUI.getCurrentGame().getPositionsStateArray()[17]);
        assertEquals(2, boardUI.getCurrentGame().getPositionsStateArray()[21]);
        //try to fly a piece from 21 to 17th position
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(17);
        //position state of 21 should not change and player 2 should have turn
        assertEquals(2, boardUI.getCurrentGame().getPositionsStateArray()[21]);
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testValidCellLocationForComputerMove() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(16);
        boardUI.getBoardPanel().performAction(16);
        assertEquals(1, boardUI.getCurrentGame().getPositionsStateArray()[16]);
    }

    @Test
    void testFlyingByComputer() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(16);
        boardUI.getBoardPanel().performAction(16);
        assertEquals(1, boardUI.getCurrentGame().getPositionsStateArray()[16]);
    }

    @Test
    void testInvalidPlacingOnOccupiedCell() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(16);
        boardUI.getBoardPanel().performAction(16);
        assertEquals(1, boardUI.getCurrentGame().getPositionsStateArray()[16]);
    }

    @Test
    void testValidMoving() throws InterruptedException {
        BoardUI boardUI = getBoardAfterAllUnputPieces();
        //Moving player 1 piece from 16th to 19th position
        boardUI.getBoardPanel().performAction(16);
        boardUI.getBoardPanel().performAction(19);

        assertEquals(1, boardUI.getCurrentGame().getPositionsStateArray()[19]);
    }

    @Test
    void testInvalidMovingOnOccupiedCell() throws InterruptedException {
        BoardUI boardUI = getBoardAfterAllUnputPieces();
        //Placing player 1 piece from 16th to 17th occupied position
        boardUI.getBoardPanel().performAction(16);
        int posStateBefore = boardUI.getCurrentGame().getPositionsStateArray()[17];
        boardUI.getBoardPanel().performAction(17);
        int posStateAfter = boardUI.getCurrentGame().getPositionsStateArray()[17];

        assertEquals(posStateBefore, posStateAfter);

        boardUI.getBoardPanel().performAction(23);
        posStateAfter = boardUI.getCurrentGame().getPositionsStateArray()[23];
        assertEquals(0, posStateAfter);
    }

    @Test
    void testInvalidMovingOnNonAdjacentCell() throws InterruptedException {
        BoardUI boardUI = getBoardAfterAllUnputPieces();
        //Placing player 1 piece from 16th to 17th occupied position
        boardUI.getBoardPanel().performAction(16);
        int posStateBefore = boardUI.getCurrentGame().getPositionsStateArray()[23];
        boardUI.getBoardPanel().performAction(23);
        int posStateAfter = boardUI.getCurrentGame().getPositionsStateArray()[23];
        assertEquals(posStateBefore, posStateAfter);

    }

    @Test
    void testValidMillRemovingOpponentPiece() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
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
        assertEquals(0, boardUI.getCurrentGame().getPositionState(13));
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testFindValidNonMillRemovingOpponentPiece() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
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
        assertEquals(0, boardUI.getCurrentGame().getPositionState(13));
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testFindHumanOpponentPiece() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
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
        assertEquals(0, boardUI.getCurrentGame().getPositionState(13));
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testValidNonMillRemovingOpponentPiece() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(2);
        assertEquals(0, boardUI.getCurrentGame().getPositionState(2));
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testInvalidRemoveMillPiece() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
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
        assertEquals(2, boardUI.getCurrentGame().getPositionState(2));
        assertEquals(0, boardUI.getCurrentGame().getCurrentPlayer());
    }

    BoardUI getBoardAfterAllUnputPieces() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        int j = 9;
        for(int i =0; i<18; i = i + 2){
            boardUI.getBoardPanel().performAction(i);
            assertEquals(j, boardUI.getCurrentGame().getUnputPiecesOfCurrentPlayer());
            boardUI.getBoardPanel().performAction(i+1);
            j--;
        }
        return boardUI;
    }

    BoardUI getNewGameBoard(){
        BoardUI boardUI = new BoardUI();
        boardUI.loadUI();
        boardUI.startNewGame();
        return boardUI;
    }

    BoardUI reduceBoardToLast3Piece() throws InterruptedException {
        BoardUI boardUI = getBoardAfterAllUnputPieces();
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(23);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(20);
        boardUI.getBoardPanel().performAction(12);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(1);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(3);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(5);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(7);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(11);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(13);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(15);
        return boardUI;
    }

}
