package pieces;

import main.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Piece {

    public int row, col;
    public int xPos, yPos;
    public boolean isWhite;
    public String name;
    public int value;

    BufferedImage sheet;

    {
        try{
            sheet = ImageIO.read(ClassLoader.getSystemResourceAsStream("chess_pieces_sprite.png"));
//                        sheet = ImageIO.read(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("chess_pieces_sprite.png")));
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    protected int sheetScale = sheet.getWidth() / 6;
    Image sprite;
    Board board;

    public Piece(Board board){

    }

    public void paint(Graphics2D g2d){

        g2d.drawImage(sprite, xPos, yPos, null);
    }

}
