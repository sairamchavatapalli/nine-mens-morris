package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Board extends JPanel {
    public static final List<List<Integer>> POSITION_TO_NEIGHBOURS;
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
    private int[] positionsState = new int[24];
    private int currentPlayer = 0;
    public static final int NUMBER_OF_STARTING_PIECES = 9;
    private int[] playerToUnputPieces = new int[2];

    static {
        List<List<Integer>> posToNeigh = new ArrayList<List<Integer>>();

        for (int i = 0; i < positionToNeighboursArray.length; i++) {
            posToNeigh.add(Collections.unmodifiableList(Arrays.asList(positionToNeighboursArray[i])));
        }

        POSITION_TO_NEIGHBOURS = Collections.unmodifiableList(posToNeigh);
    }


    public Board() {
        // Adding the listener for mouse events
        addMouseListener(new Controller());
        playerToUnputPieces[0] = playerToUnputPieces[1] = NUMBER_OF_STARTING_PIECES;
        repaint();
    }

    // Find the cordinates of the given position
    Point getPositionCoords(int position) {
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

    private void tooglePlayer() {
        currentPlayer = (currentPlayer + 1) % 2;
    }

    private void decreaseUnputPiecesOfCurrentPlayer() {
        playerToUnputPieces[currentPlayer]--;
    }

    @Override
    // Creating the UI by overiding paint component
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        super.setBackground(Color.cyan);

        // Draw the lines between adjacent points
        for (int i = 0; i < 24; i++) {
            for (int j : POSITION_TO_NEIGHBOURS.get(i)) {
                Point start = getPositionCoords(i);
                Point end = getPositionCoords(j);
                g.drawLine(start.x, start.y, end.x, end.y);
            }
        }

        for (int i = 0; i < 24; i++) {
            Point coords = getPositionCoords(i);
            g.fillOval(coords.x - 5, coords.y - 5, 10, 10);
        }

        // Create pieces on the board
        for (int i = 0; i < 24; i++) {
            if(positionsState[i] != 0){
                if (positionsState[i] == 1) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.BLACK);
                }
                Point coords = getPositionCoords(i);
                g.fillOval(coords.x - 20, coords.y - 20, 40, 40);
                g.drawOval(coords.x - 20, coords.y - 20, 40, 40);
            }

        }

    }

    public boolean isMoveValid(int position) {
        if (positionsState[position] != 0) {
            return false;
        }
        if(playerToUnputPieces[currentPlayer] < 1){
            return  false;
        }
        return true;
    }

    private class Controller extends MouseAdapter {
        @Override
        // Trigger when mouse clicked on the board and find the positions
        public void mouseClicked(MouseEvent e) {
            int x = e.getX();
            int y = e.getY();

            for (int i = 0; i < 24; i++) {
                Point coords = getPositionCoords(i);

                if (coords.x - 20 <= x && x <= coords.x + 20
                        && coords.y - 20 <= y && y <= coords.y + 20) {
                    if (isMoveValid(i)) {
                        if (currentPlayer == 0) {
                            positionsState[i] = 1;
                        } else {
                            positionsState[i] = 2;
                        }
                        decreaseUnputPiecesOfCurrentPlayer();
                        tooglePlayer();
                    }
                    repaint();
                    break;
                }
            }
        }
    }

}
