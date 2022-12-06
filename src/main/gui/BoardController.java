package main.gui;

import main.model.BoardState;
import main.model.Move;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.List;

import javax.swing.JPanel;

public class BoardController extends JPanel {
    private BoardState board;
    private BoardUI.MoveExecutor moveExecutor;
    private Move move;
    private int positionSelected;
    private boolean doMakeMove;
    private boolean isComputer;

    public BoardController() {
        addMouseListener(new Controller());
    }

    public void setBoard(BoardState board, BoardUI.MoveExecutor moveExecutor, boolean isComputer) {
        this.board = board;
        this.doMakeMove = false;
        this.move = null;
        this.moveExecutor = moveExecutor;
        board.setMillFormedByLastMove(false);
        this.positionSelected = -1;
        this.isComputer = isComputer;
        repaint();
    }

    public void makeMove() {
        this.doMakeMove = true;
    }

    // Find the cordinates for the selected position
    public Point getPositionCoords(int position) {
        Point result = new Point();

        int margin = 30;
        int width = getSize().width - 2 * margin;
        int height = getSize().height - 2 * margin;
        int metric = Math.min(width, height);
        int positionSpace = metric / 6;

        int row = position / 3;
        if (row < 3) {
            result.x = row * positionSpace + (position % 3) * (metric - 2 * row * positionSpace) / 2;
            result.y = row * positionSpace;
        } else if (row == 3) {
            result.x = (position % 3) * positionSpace;
            result.y = row * positionSpace;
        } else {
            Point point = getPositionCoords(23 - position);
            point.x -= margin;
            point.y -= margin;
            result.x = metric - point.x;
            result.y = metric - point.y;
        }

        result.x += margin;
        result.y += margin;

        return result;
    }

    // Created UI by overriding the paint method of swing
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        super.setBackground(Color.lightGray);

        // Creates the board layout
        for (int i = 0; i < 24; i++) {
            for (int j : BoardState.POSITION_TO_NEIGHBOURS.get(i)) {
                Point start = getPositionCoords(i);
                Point end = getPositionCoords(j);
                g.drawLine(start.x, start.y, end.x, end.y);
            }
        }
        labelAxis(g);

        // Place the ovals on the 24 positions
        for (int i = 0; i < 24; i++) {
            Point coords = getPositionCoords(i);
            g.fillOval(coords.x - 5, coords.y - 5, 10, 10);
        }

        int[] tempPosState = Arrays.copyOf(board.getPositionsStateArray(), board.getPositionsStateArray().length);
        if(board.isMillFormedByLastMove()){
            tempPosState[move.getToPosition()] = board.getCurrentPlayer() + 1;
            if(move.getFromPosition() >= 0){
                tempPosState[move.getFromPosition()] = board.getCurrentPlayer() - 1;
            }

        }
        for (List<Integer> millsOrder: BoardState.POSSIBLE_MILLS){
            if ((tempPosState[millsOrder.get(0)] != 0)
            && (tempPosState[millsOrder.get(0)] == tempPosState[millsOrder.get(1)])
            && (tempPosState[millsOrder.get(1)] == tempPosState[millsOrder.get(2)])){
                Point start = getPositionCoords(millsOrder.get(0));
                Point end = getPositionCoords(millsOrder.get(2));
                Color clr = g.getColor();
                g.setColor(Color.magenta);
                g.drawLine(start.x, start.y, end.x, end.y);
                g.setColor(clr);
            }
        }

        // Placing pieces on selected postion
        for (int i = 0; i < 24; i++) {
            if (move != null && i == move.getFromPosition()) {
                continue;
            }

            // Pick the color based on the player
            if (board.getPositionState(i) != 0 || (move != null && move.getToPosition() == i)) {
                if (positionSelected == i) {
                    g.setColor(Color.RED);
                } else if (board.getPositionState(i) == 1 || (move != null && move.getToPosition() == i && board.getCurrentPlayer() == 0) ) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.BLACK);
                }

                Point coords = getPositionCoords(i);
                g.fillOval(coords.x - 20, coords.y - 20, 40, 40);

                g.setColor(Color.BLACK);
                g.drawOval(coords.x - 20, coords.y - 20, 40, 40);
            }
        }
    }

    private void labelAxis(Graphics g){
        int xPosition = getPositionCoords(0).x - 25;
        g.drawString("7", xPosition, getPositionCoords(0).y);
        g.drawString("6", xPosition, getPositionCoords(3).y);
        g.drawString("5", xPosition, getPositionCoords(6).y);
        g.drawString("4", xPosition, getPositionCoords(9).y);
        g.drawString("3", xPosition, getPositionCoords(15).y);
        g.drawString("2", xPosition, getPositionCoords(18).y);
        g.drawString("1", xPosition, getPositionCoords(21).y);

        int yPosition = getPositionCoords(21).y + 25;
        g.drawString("a", getPositionCoords(0).x, yPosition);
        g.drawString("b", getPositionCoords(3).x, yPosition);
        g.drawString("c", getPositionCoords(6).x, yPosition);
        g.drawString("d", getPositionCoords(7).x, yPosition);
        g.drawString("e", getPositionCoords(8).x, yPosition);
        g.drawString("f", getPositionCoords(13).x, yPosition);
        g.drawString("g", getPositionCoords(14).x, yPosition);
    }


    private class Controller extends MouseAdapter {

        // Triggered when mouse event happened
        @Override
        public void mouseClicked(MouseEvent e) {
             if (!doMakeMove || (isComputer && board.getCurrentPlayer() != 0) || board.hasCurrentPlayerLost()) {
                return;
            }

            int x = e.getX();
            int y = e.getY();
            int clickedOnPosition = findClickedOnPosition(x, y);

            //If it is clicked on any one of valid 24 position
            // then clickedOnPosition will have that actual position number instead of -1.

            if(clickedOnPosition >= 0){
                try {
                    performAction(clickedOnPosition);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                repaint();
            }
        }

    }

    public void performAction(int clickedOnPosition) throws InterruptedException {
//        System.out.println("boardUI.getBoardPanel().performAction(" + clickedOnPosition + ");");
        //If mill is already formed then remove the opponent piece from clicked position
        if(board.isMillFormedByLastMove()){
            removeOpponentPiece(clickedOnPosition);
        } else if(clickedOnExistingPositionForSamePlayer(clickedOnPosition)) {
            //If clicked on existing position for same player then select or unselect that position

            //If position is already selected and clicked on same position then unselect that position
            // else select that position for move or fly
            positionSelected = selectPosition(positionSelected, clickedOnPosition);
        } else {
            placeOrMovePieces(clickedOnPosition);
        }
    }

    public void removeOpponentPiece(int clickedOnPosition) throws InterruptedException {
        //isValidOpponentPieceRemoved - true when
        // clicked position is of opponent position
        // and
        // (clicked position is not part of mill when opponent has non mill position available
        // or
        // clicked position is part of mill when opponent has only mill position available)

        // In all other cases return false
        if (isValidOpponentPieceRemoved(clickedOnPosition)) {
            //Execute move of removing opponent
            moveExecutor.makeMove(new Move(move.getFromPosition(), move.getToPosition(), clickedOnPosition));
            move = null;
            board.setMillFormedByLastMove(false);
            if(isComputer) {
                doMakeMove = false;
            }
        }
    }
    public void placeOrMovePieces(int clickedOnPosition) throws InterruptedException {
        //If mill is not formed and position clicked is empty then
        // either we put a piece to empty position
        // or
        // if move is valid then move selected position to clicked position (adjacent or flying move)

        move = getMoveIfClickedOnEmptyPosition(clickedOnPosition);
        //If move is null then either it was not empty
        // or can not move to clicked position (adjacent or flying move)

        if(move != null){
            //If move is valid then reset position selected
            positionSelected = -1;
            // Checking if the piece complete the mill
            if (isMillFormedByThisMove()) {
                //If mill is formed then we wait to remove opponent piece then only we complete move.
                //For now, we just set millFormed flag to true and wait for
                // player to remove opponent piece
                board.setMillFormedByLastMove(true);
            } else {
                // If mill is not formed by current move then complete this move
                moveExecutor.makeMove(move);

                if(isComputer) {
                    doMakeMove = false;
                }
                
                move = null;
            }
        }
    }

    public boolean isMillFormedByThisMove(){
        return board.doesPieceCompleteMill(move.getFromPosition(), move.getToPosition(), board.getCurrentPlayer());
    }

    public boolean isValidOpponentPieceRemoved(int positionClicked){
        //isValidOpponentPieceRemoved - true when
        // clicked position is of opponent position
        // and
        // (clicked position is not part of mill when opponent has non mill position available
        // or
        // clicked position is part of mill when opponent has only mill position available)

        // In all other cases return false

        //Checking if position selected is occupied by opponent or not
        if (board.getPositionState(positionClicked) == board.getOtherPlayer() + 1) {
            //If position selected is occupied by opponent then check if all pieces are from Mill
            boolean areAllOtherPlayerPiecesFromMill = board.areAllPiecesFromMill(board.getOtherPlayer());

            // Remove the opponent piece if the piece is not from the mill
            if (areAllOtherPlayerPiecesFromMill || !board.doesPieceCompleteMill(-1, positionClicked, board.getOtherPlayer())) {
                if(board.isMoveValid(new Move(move.getFromPosition(), move.getToPosition(), positionClicked))){
                    return true;
                }
            }
        }
        return false;
    }

    public Move getMoveIfClickedOnEmptyPosition(int positionClicked){
        // Initializing the move if selected position is empty
        if (board.getPositionState(positionClicked) == 0) {
            Move move2;
            //positionSelected = -1  -> It means putting one of first 9 pieces
            if (positionSelected == -1) {
                move2 = new Move(positionClicked);
            } else {

                //Below is adjacent move
                //For all other positionSelected, move from already selected position to clicked position
                move2 = new Move(positionSelected, positionClicked);
            }

            //Determine if move is valid
            if(board.isMoveValid(move2)){
                return move2;
            }
        }
        return null;
    }

    public boolean clickedOnExistingPositionForSamePlayer(int positionClicked){
        // If Current player is 0 then position state should be 1 (for player 0, we are keeping state as 1)
        // If Current player is 1 then position state should be 2 (for player 1, we are keeping state as 2)
        if (board.getPositionState(positionClicked) == board.getCurrentPlayer() + 1) {
            return true;
        }
        return false;
    }

    public int selectPosition(int positionSelected, int positionClicked){
        //If position is already selected and clicked on same position then unselect that position
        // else select that position for move or fly
        if(positionSelected == positionClicked){
            return -1;
        } else{
            return positionClicked;
        }
    }

    public int findClickedOnPosition(int x, int y){

        //Iterate through all position, we are checking for range of 20 pixel in all direction.
        //If found then return the position.
        //Position of board is
        //      0           1           2
        //          3       4       5
        //              6   7   8
        //      9   10  11      12  13  14
        //              15  16  17
        //          18      19      20
        //      21          22          23
        for (int position=0; position<BoardState.NUMBER_OF_POSITIONS; position++){
            Point coords = getPositionCoords(position);
            if (coords.x - 20 <= x && x <= coords.x + 20
                    && coords.y - 20 <= y && y <= coords.y + 20){
                return position;
            }
        }
        return -1;
    }
}
