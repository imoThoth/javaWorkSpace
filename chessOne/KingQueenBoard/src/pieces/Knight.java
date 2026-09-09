package pieces;

import main.Board;

import java.awt.image.BufferedImage;

public class Knight extends Piece{

    public Knight(Board board, int row, int col, boolean isWhite) {
        super(board);
        this.col = col;
        this.row = row;
        this.xPos = row * board.tileSize;
        this.yPos = col * board.tileSize;

        this.isWhite = isWhite;
        this.name = "Knight";

        this.sprite = sheet.getSubimage(3 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale).getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);
    }
}
