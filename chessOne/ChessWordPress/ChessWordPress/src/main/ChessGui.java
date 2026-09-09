package main;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * Main user interface
 * Responsible for displaying application frame
 * Responsible for drawing background and pieces
 */
public class ChessGui extends JPanel {

    Image imgBackground;

    public ChessGui(){
        URL urlBackGroundImg = getClass()
                .getResource("images/board.png");


        this.imgBackground = new ImageIcon(urlBackGroundImg).getImage();
    }

    public static void main(String[] args) {
        new ChessGui();
    }



}
