package gui;

import javax.swing.*;
import java.awt.*;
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
    static {
        List<List<Integer>> posToNeigh = new ArrayList<List<Integer>>();

        for (int i = 0; i < positionToNeighboursArray.length; i++) {
            posToNeigh.add(Collections.unmodifiableList(Arrays.asList(positionToNeighboursArray[i])));
        }

        POSITION_TO_NEIGHBOURS = Collections.unmodifiableList(posToNeigh);
    }

    public void Board() {
        repaint();
    }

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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        super.setBackground(Color.cyan);

        for (int i = 0; i < 24; i++) {
            for (int j : POSITION_TO_NEIGHBOURS.get(i)) {
                Point start = getPositionCoords(i);
                Point end = getPositionCoords(j);
                g.drawLine(start.x, start.y, end.x, end.y);
            }
        }
    }

}
