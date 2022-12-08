package test;

import main.gui.BoardUI;
import main.model.BoardState;
import main.model.Move;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardStateComputerTest {

    @Test
    void testValidFormingMillAtEndOfStraightLine() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(9);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(21);

        assertEquals(true, boardUI.getCurrentGame().isMillFormedByLastMove());
        assertEquals(0, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testValidFormingMillAtMiddleOfStraightLine() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(9);

        assertEquals(true, boardUI.getCurrentGame().isMillFormedByLastMove());
        assertEquals(0, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testInvalidFormingMillAtCorner() throws InterruptedException {
        BoardUI boardUI = getNewGameBoard();
        boardUI.getBoardPanel().performAction(0);
        boardUI.getBoardPanel().performAction(2);
        boardUI.getBoardPanel().performAction(21);
        boardUI.getBoardPanel().performAction(14);
        boardUI.getBoardPanel().performAction(1);

        assertEquals(false, boardUI.getCurrentGame().isMillFormedByLastMove());
        assertEquals(1, boardUI.getCurrentGame().getCurrentPlayer());
    }

    @Test
    void testAreAllPiecesFromMill(){
        BoardState boardState = new BoardState();
        boardState.makeMove(new Move(-1, 0));
        boardState.makeMove(new Move(-1, 1));
        boardState.makeMove(new Move(-1, 2));
        assertEquals(true, boardState.areAllPiecesFromMill(0));
    }

    @Test
    void testNotAllPiecesFromMill(){
        BoardState boardState = new BoardState();
        boardState.makeMove(new Move(-1, 0));
        boardState.makeMove(new Move(-1, 1));
        boardState.makeMove(new Move(-1, 3));
        assertEquals(false, boardState.areAllPiecesFromMill(0));
    }

    @Test
    void testIsMoveValid(){
        BoardState boardState = new BoardState();
        boardState.makeMove(new Move(-1, 0));
        boardState.makeMove(new Move(-1, 2));
        boardState.makeMove(new Move(-1, 3));
        boardState.makeMove(new Move(-1, 4));
        boardState.makeMove(new Move(-1, 5));
        boardState.makeMove(new Move(-1, 6));
        boardState.makeMove(new Move(-1, 7));
        boardState.makeMove(new Move(-1, 8));
        boardState.makeMove(new Move(-1, 9));
        assertEquals(true, boardState.isMoveValid(new Move(0, 1)));
        assertEquals(false, boardState.isMoveValid(new Move(0, 23)));
    }

    @Test
    void doesPieceCompleteMill(){
        BoardState boardState = new BoardState();
        boardState.makeMove(new Move(-1, 0));
        boardState.makeMove(new Move(-1, 9));
        assertEquals(true, boardState.doesPieceCompleteMill(-1, 21, 0));
        assertEquals(false, boardState.doesPieceCompleteMill(-1, 23, 0));
    }

    BoardUI getNewGameBoard(){
        BoardUI boardUI = new BoardUI();
        boardUI.setComputer(true);
        boardUI.loadUI();
        boardUI.setComputer(true);
        boardUI.startNewGame();
        return boardUI;
    }

}
