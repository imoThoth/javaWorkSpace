package main;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        //https://www.youtube.com/watch?v=Uu4T95xHQJs&list=PLl7KmbUadlDdXBA9TTVjpGguPoiXqF11R&index=3&ab_channel=ShaneField

        JFrame frame = new JFrame();
        frame.setMinimumSize(new Dimension(1000, 1000));
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null);

        frame.getContentPane().setBackground(Color.BLACK);

        Board board = new Board();
        frame.add(board);

        frame.setVisible(true);
    }
}