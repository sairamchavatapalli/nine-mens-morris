package model;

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

    public int getToPosition() {
        return toPosition;
    }

    public int getFromPosition() {
        return fromPosition;
    }

    public int getPositionOfTakenPiece() {
        return positionOfTakenPiece;
    }
}
