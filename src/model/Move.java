package model;

public final class Move {

    private final int toPosition;

    public Move(int toPosition) {
        if (toPosition < 0 || toPosition >= BoardState.NUMBER_OF_POSITIONS) {
            throw new IllegalArgumentException();
        }
        this.toPosition = toPosition;
    }


    public int getToPosition() {
        return toPosition;
    }
}
