package chess;

public class Knight extends Piece {
    public Knight(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.KNIGHT;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);
        //Learned this goes in an L shape 2 one way 1 the other
        boolean lShape = (dr == 2 && dc == 1) || (dr == 1 && dc == 2);
        return lShape && isEmptyOrEnemy(board, toRow, toCol);
    }
}
