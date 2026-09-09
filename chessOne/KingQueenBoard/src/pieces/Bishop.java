package pieces;

import main.Board;

import java.awt.*;

public class Bishop extends Piece{

    public Bishop(Board board, int row, int col, boolean isWhite){

        super(board);
        this.row = row;
        this.col = col;
        this.name = "Bishop";
        this.isWhite = isWhite;

        this.xPos = row * board.tileSize;
        this.yPos = col * board.tileSize;

        this.sprite = sheet.getSubimage(2 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale)
                .getScaledInstance(board.tileSize, board.tileSize, Image.SCALE_SMOOTH);
    }
}
