package pieces;

import main.Board;

import java.awt.*;

public class Pawn extends Piece {

    public Pawn(Board board, int row, int col, boolean isWhite){
        super(board);
        this.row = row;
        this.col = col;
        this.isWhite = isWhite;
        this.name = "Pawn";

        this.xPos = row * board.tileSize;
        this.yPos = col * board.tileSize;

        this.sprite = sheet.getSubimage(5 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale)
                .getScaledInstance(board.tileSize, board.tileSize, Image.SCALE_SMOOTH);
    }
}
