package chess;

public class Rook extends Piece {
    public Rook(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.ROOK;
    }

    //Rooks go in straight lines so only the row OR the col can change but not both
    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);
        boolean straight = (dr == 0) != (dc == 0);
        return straight && isPathClear(board, fromRow, fromCol, toRow, toCol) && isEmptyOrEnemy(board, toRow, toCol);
    }
}