package pieces;

import main.Board;

import java.awt.*;

public class Rook extends Piece{

    public Rook(Board board, int row, int col, boolean isWhite) {
        super(board);
        this.col = col;
        this.row = row;
        this.xPos = row * board.tileSize;
        this.yPos = col * board.tileSize;

        this.isWhite = isWhite;
        this.name = "Rook";

        this.sprite = sheet.getSubimage(4 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale)
                .getScaledInstance(board.tileSize, board.tileSize, Image.SCALE_SMOOTH);
    }
}
