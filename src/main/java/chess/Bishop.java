package chess;

public class Bishop extends Piece {
    public Bishop(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.BISHOP;
    }

    //Bishops go diagonal so rows and cols change by the same amount
    @Override
    public MoveTypes canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);
        boolean diagonal = dr == dc && dr > 0;
        boolean result = diagonal && isPathClear(board, fromRow, fromCol, toRow, toCol) && isEmptyOrEnemy(board, toRow, toCol);
        if(result){
            return MoveTypes.TRUE;
        } else {
            return MoveTypes.FALSE;
        }
    }
}