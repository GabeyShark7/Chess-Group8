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

        // to the right castle
        /* if(moveCount == 0){
            if(board.getPiece(toRow,7) != null) {
                if (toCol - fromCol == 2 && isPathClear(board, fromRow, fromCol, toRow, 7)
                        && board.getPiece(toRow, 7).getRank() == Rank.ROOK
                        && board.getPiece(toRow, 7).getMoveCount() == 0) {
                    return MoveTypes.CASTLE;
                }
            }
            if(board.getPiece(toRow,0) != null) {
                if (toCol - fromCol == -2 && isPathClear(board, fromRow, fromCol, toRow, 0)
                        && board.getPiece(toRow, 0).getRank() == Rank.ROOK
                        && board.getPiece(toRow, 0).getMoveCount() == 0) {
                    return MoveTypes.CASTLE;
                }
            }
        } */
        boolean straight = (dr == 0) != (dc == 0);
        if(moveCount == 0){
            if(toCol - fromCol == 2) {
                Piece r = board.getPiece(fromRow, 7);
                if (r != null && r.getMoveCount() == 0 && r.getColor() == this.color) {
                    if (straight && isPathClear(board, fromRow, fromCol, toRow, 7)) {
                        return MoveTypes.CASTLE;
                    }
                }
            } else if (toCol - fromCol == -2){
                Piece r = board.getPiece(fromRow, 0);
                if (r != null && r.getMoveCount() == 0 && r.getColor() == this.color) {
                    if (straight && isPathClear(board, fromRow, fromCol, toRow, 0)) {
                        return MoveTypes.CASTLE;
                    }
                }
            }

        }

        if(result){
            return MoveTypes.TRUE;
        } else {
            return MoveTypes.FALSE;
        }
    }
}