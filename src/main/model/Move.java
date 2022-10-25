package main.model;

public final class Move {

    private final int toPosition;
    private final int fromPosition;

    private final int positionOfTakenPiece;

    public Move(int toPosition) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }
        this.toPosition = toPosition;
        this.fromPosition = -1;
        this.positionOfTakenPiece = -1;
    }

    public Move(int fromPosition, int toPosition) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS
                || fromPosition < -1 || fromPosition >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }

        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
        this.positionOfTakenPiece = -1;
    }

    public Move(int fromPosition, int toPosition, int positionOfTakenPiece) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS
                || fromPosition < -1 || fromPosition >= BoardState.NUMBER_OF_POSITIONS
                || positionOfTakenPiece < 0 || positionOfTakenPiece >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }

        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
        this.positionOfTakenPiece = positionOfTakenPiece;
    }

    // Return the source position
    public int getToPosition() {
        return toPosition;
    }

    // Return the destination position
    public int getFromPosition() {
        return fromPosition;
    }

    // Return the position of removing piece
    public int getPositionOfTakenPiece() {
        return positionOfTakenPiece;
    }
}
