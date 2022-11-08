package main.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BoardState {
    public static final int NUMBER_OF_POSITIONS = 24;
    public static final int NUMBER_OF_STARTING_PIECES = 9;
    public static final List<List<Integer>> POSITION_TO_NEIGHBOURS;

    public static final boolean IS_FLYING_ALLOWED = true;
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

    public static final List<List<Integer>> POSSIBLE_MILLS;
    private static final Integer[][] possibleMillsArrsy = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {9, 10, 11},
            {12, 13, 14},
            {15, 16, 17},
            {18, 19, 20},
            {21, 22, 23},
            {0, 9, 21},
            {3, 10, 18},
            {6, 11, 15},
            {1, 4, 7},
            {16, 19, 22},
            {8, 12, 17},
            {5, 13, 20},
            {2, 14, 23},
    };

    static {
        List<List<Integer>> posToNeigh = new ArrayList<List<Integer>>();

        for (int i = 0; i < positionToNeighboursArray.length; i++) {
            posToNeigh.add(Collections.unmodifiableList(Arrays.asList(positionToNeighboursArray[i])));
        }

        POSITION_TO_NEIGHBOURS = Collections.unmodifiableList(posToNeigh);

        List<List<Integer>> possMills = new ArrayList<List<Integer>>();

        for (int i = 0; i < possibleMillsArrsy.length; i++) {
            possMills.add(Collections.unmodifiableList(Arrays.asList(possibleMillsArrsy[i])));
        }

        POSSIBLE_MILLS = Collections.unmodifiableList(possMills);

    }

    private int[] positionsState;
    private int currentPlayer;
    private int[] playerToUnputPieces;
    private int[] playerToRemainingPieces;
    private boolean millFormedByLastMove;

    public boolean isMillFormedByLastMove() {
        return millFormedByLastMove;
    }

    public void setMillFormedByLastMove(boolean millFormedByLastMove) {
        this.millFormedByLastMove = millFormedByLastMove;
    }

    public int[] getPositionsStateArray() {
        return positionsState;
    }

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

    // Return the postion state for the given position
    public int getPositionState(int position) {
        if (position < 0 || position >= NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }

        return positionsState[position];
    }

    // Return current player
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    // Return other player
    public int getOtherPlayer() {
        return (currentPlayer + 1) % 2;
    }

    // Return the Unused pieces for the player
    public int getUnputPiecesOfCurrentPlayer() {
        return playerToUnputPieces[currentPlayer];
    }

    // Decrease the pieces count for the player
    private void decreaseUnputPiecesOfCurrentPlayer() {
        playerToUnputPieces[currentPlayer]--;
    }

    // Place the piece on the board
    private void putOnBoard(int position, int player) {
        positionsState[position] = player + 1;
    }

    // Remove the piece from the board
    private void removeFromBoard(int position) {
        positionsState[position] = 0;
    }

    // Return remianing pieces for the player
    public int getRemainingPiecesOfCurrentPlayer() {
        return playerToRemainingPieces[currentPlayer];
    }

    // Check if the mill is formed for given player
    public boolean areAllPiecesFromMill(int player) {
        for (int i = 0; i < positionsState.length; i++) {
            if (positionsState[i] == player + 1 && !doesPieceCompleteMill(-1, i, player)) {
                return false;
            }
        }

        return true;
    }

    // Toggle the player
    public void togglePlayer() {
        currentPlayer = getOtherPlayer();
    }

    // Function to execute the move
    public void makeMove(Move move) {

        // Decrease the pieces if it not moving form other place
        if (move.getFromPosition() == -1) {
            decreaseUnputPiecesOfCurrentPlayer();
        } else {
            removeFromBoard(move.getFromPosition());
        }

        // Place the piece on the board
        putOnBoard(move.getToPosition(), currentPlayer);

        if (move.getPositionOfTakenPiece() != -1) {
            removeFromBoard(move.getPositionOfTakenPiece());
            playerToRemainingPieces[getOtherPlayer()]--;
        }
    }

    // Function to check whether player loss the game
    public boolean hasCurrentPlayerLost() {
        return getRemainingPiecesOfCurrentPlayer() < 3
                || hasPlayerValidMoves();
    }

    // Function to check for player has valid moves
    public boolean hasPlayerValidMoves() {

        if (getUnputPiecesOfCurrentPlayer() > 0) {
            for (int i = 0; i < positionsState.length; i++) {
                if (positionsState[i] == 0) {
                    return false;
                }
            }
        } else {
            if (getRemainingPiecesOfCurrentPlayer() > 3 || !IS_FLYING_ALLOWED) {
                for (int i = 0; i < positionsState.length; i++) {
                    if (positionsState[i] == currentPlayer + 1) {
                        for (int neighbour : POSITION_TO_NEIGHBOURS.get(i)) {
                            if (positionsState[neighbour] == 0) {
                                return false;
                            }
                        }
                    }
                }
            } else {
                for (int i = 0; i < positionsState.length; i++) {
                    if (positionsState[i] == currentPlayer + 1) {
                        for (int j = 0; j < positionsState.length; j++) {
                            if (positionsState[j] == 0) {
                                return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    // Function to check for the given move is valid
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

    // Function to check the given move form a mill
    public boolean doesPieceCompleteMill(int removeFromPosition, int position, int player) {
        int positionState = player + 1;

        for (List<Integer> millCoords : POSSIBLE_MILLS) {
            if (millCoords.contains(position)) {
                boolean result = true;
                for (int i : millCoords) {
                    if (i == removeFromPosition) {
                        result = false;
                    } else if (i != position && positionsState[i] != positionState) {
                        result = false;
                    }
                }
                if (result) {
                    return true;
                }
            }
        }

        return false;
    }
}
