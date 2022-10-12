package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BoardState {
    public static final int NUMBER_OF_POSITIONS = 24;
    public static final int NUMBER_OF_STARTING_PIECES = 9;
    public static final List<List<Integer>> POSITION_TO_NEIGHBOURS;

    public static final boolean IS_FLYING_ALLOWED = false;
    private static final Integer[][] positionToNeighboursArray = {
            {1, 9},
            {0, 2, 4},
            {1, 14},
            {4, 10},
            {1, 3, 5, 7},
            {4, 13},
            {7, 11},
            {4, 6, 8},
            {7, 12},
            {0, 10, 21},
            {3, 9, 11, 18},
            {6, 10, 15},
            {8, 13, 17},
            {5, 12, 14, 20},
            {2, 13, 23},
            {11, 16},
            {15, 17, 19},
            {12, 16},
            {10, 19},
            {16, 18, 20, 22},
            {13, 19},
            {9, 22},
            {19, 21, 23},
            {14, 22},
    };

    static {
        List<List<Integer>> posToNeigh = new ArrayList<List<Integer>>();

        for (int i = 0; i < positionToNeighboursArray.length; i++) {
            posToNeigh.add(Collections.unmodifiableList(Arrays.asList(positionToNeighboursArray[i])));
        }

        POSITION_TO_NEIGHBOURS = Collections.unmodifiableList(posToNeigh);

    }

    private int[] positionsState;
    private int currentPlayer;
    private int[] playerToUnputPieces;
    private int[] playerToRemainingPieces;

    public BoardState() {
        positionsState = new int[24];
        for (int i = 0; i < positionsState.length; i++) {
            positionsState[i] = 0;
        }

        currentPlayer = 0;
        playerToUnputPieces = new int[2];
        playerToUnputPieces[0] = playerToUnputPieces[1] = NUMBER_OF_STARTING_PIECES;
        playerToRemainingPieces = new int[2];
        playerToRemainingPieces[0] = playerToRemainingPieces[1] = NUMBER_OF_STARTING_PIECES;
    }

    public int getPositionState(int position) {
        if (position < 0 || position >= NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }

        return positionsState[position];
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public int getOtherPlayer() {
        return (currentPlayer + 1) % 2;
    }

    public int getUnputPiecesOfCurrentPlayer() {
        return playerToUnputPieces[currentPlayer];
    }

    private void decreaseUnputPiecesOfCurrentPlayer() {
        playerToUnputPieces[currentPlayer]--;
    }

    private void putOnBoard(int position, int player) {
        positionsState[position] = player + 1;
    }

    private void removeFromBoard(int position) {
        positionsState[position] = 0;
    }

    public int getRemainingPiecesOfCurrentPlayer() {
        return playerToRemainingPieces[currentPlayer];
    }

    private void tooglePlayer() {
        currentPlayer = getOtherPlayer();
    }

    public void makeMove(Move move) {
        if (move.getFromPosition() == -1) {
            decreaseUnputPiecesOfCurrentPlayer();
        } else {
            removeFromBoard(move.getFromPosition());
        }
        putOnBoard(move.getToPosition(), currentPlayer);
        tooglePlayer();
    }

    public boolean isMoveValid(Move move) {
        if (positionsState[move.getToPosition()] != 0) {
            return false;
        }
        if (move.getFromPosition() != -1) {
            if ((getRemainingPiecesOfCurrentPlayer() > 3 || !IS_FLYING_ALLOWED)
                    && !POSITION_TO_NEIGHBOURS.get(move.getFromPosition()).contains(move.getToPosition())) {
                return false;
            }

            if (getUnputPiecesOfCurrentPlayer() > 0) {
                return false;
            }
        } else {
            if (getUnputPiecesOfCurrentPlayer() == 0) {
                return false;
            }
        }

        return true;
    }
}

