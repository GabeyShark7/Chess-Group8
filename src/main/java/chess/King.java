package chess;

public class King extends Piece {
    public King(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.KING;
    }

    //chess.King moves one square in any direction and castling can come later
    @Override
    public MoveTypes canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);

        //dr + dc > 0 makes sure it actually moves somewhere

        boolean result = dr <= 1 && dc <= 1 && (dr + dc > 0) && isEmptyOrEnemy(board, toRow, toCol);
        if(result){
            return MoveTypes.TRUE;
        } else {
            return MoveTypes.FALSE;
        }
    }
}