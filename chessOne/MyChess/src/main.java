import javax.swing.*;
import java.awt.*;

public class main {

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setMinimumSize(new Dimension(800, 800));
        frame.setLayout(new GridLayout());

        Board chesBoard = new Board();
//        frame.getContentPane().setBackground(Color.BLACK);
        frame.add(chesBoard);
        frame.setVisible(true);
    }
}
