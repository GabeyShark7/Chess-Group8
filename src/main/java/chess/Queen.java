package chess;

public class Queen extends Piece {
    public Queen(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.QUEEN;
    }

    //chess.Queen is basically a rook and bishop combined
    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);
        boolean straight = (dr == 0) != (dc == 0);
        boolean diagonal = dr == dc && dr > 0;
        return (straight || diagonal) && isPathClear(board, fromRow, fromCol, toRow, toCol) && isEmptyOrEnemy(board, toRow, toCol);
    }
}