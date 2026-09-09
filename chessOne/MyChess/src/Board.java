import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {

    private final int tileSize = 64;

    private final int row = 8;
    private final int col = 8;

    public Board(){
        new GridLayout(row, col);
        this.setPreferredSize(new Dimension(tileSize * row, tileSize * row));
    }

    @Override
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        // Cast to Graphics2D for better control
        Graphics2D g2d = (Graphics2D) g;

        for(int c = 0; c <= col; c++){
            for(int r = 0; r <= row; r++){
                if(r % 2 == 0){
                    g2d.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
                    g2d.setColor(Color.BLACK);
                }
            }
        }

        // Set the color for the squares
//        g2d.setColor(Color.BLUE);
//
//        // Draw squares in different sections of the JFrame
//        // Each square will be 100x100
//
//        // Top-left corner (50, 50) is the starting point
//        g2d.fillRect(50, 50, 100, 100);
//
//        // Top-right corner (650, 50)
//        g2d.fillRect(650, 50, 100, 100);
//
//        // Bottom-left corner (50, 650)
//        g2d.fillRect(50, 650, 100, 100);
//
//        // Bottom-right corner (650, 650)
//        g2d.fillRect(650, 650, 100, 100);

//        super.paintComponent(g);
//
//        g.setColor(Color.YELLOW);
//        g.fillOval(10, 10, 200, 200);
//        // draw Eyes
//        g.setColor(Color.BLACK);
//        g.fillOval(55, 65, 30, 30);
//        g.fillOval(135, 65, 30, 30);
//        // draw Mouth
//        g.fillOval(50, 110, 120, 60);
//        // adding smile
//        g.setColor(Color.YELLOW);
//        g.fillRect(50, 110, 120, 30);
//        g.fillOval(50, 120, 120, 40);


    }
}
