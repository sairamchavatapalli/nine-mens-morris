package model;

public final class Move {

    private final int toPosition;
    private final int fromPosition;

    public Move(int toPosition) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }
        this.toPosition = toPosition;
        this.fromPosition = -1;
    }

    public Move(int fromPosition, int toPosition) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS
                || fromPosition < -1 || fromPosition >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }

        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
    }

    public int getToPosition() {
        return toPosition;
    }

    public int getFromPosition() {
        return fromPosition;
    }
}
