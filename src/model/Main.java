package model;

import gui.*;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame game = new JFrame("Nine Men's Morris");

        // Creating the UI board
        Board boardPanel = new Board();

        game.add(boardPanel, BorderLayout.CENTER);

        game.setSize(600, 700);

        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }
}
