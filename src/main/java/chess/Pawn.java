package chess;

public class Pawn extends Piece {
    public Pawn(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.PAWN;
    }

    @Override
    public MoveTypes canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        //White moves up the board which is row -1
        //Black moves down the board which is row +1
        int dir;
        int startRow;
        if (color.equals(PieceColor.WHITE)) {
            dir = -1;
            startRow = 6;
        } else {
            dir = 1;
            startRow = 1;
        }

        //No Math.abs on rows because direction matters for pawns
        int dr = toRow - fromRow;
        int dc = Math.abs(toCol - fromCol);
        Piece target = board.getPiece(toRow, toCol);

        // Use "attack" rules always when enemies turn for checking check
        if (board.getTurn() == color) {
            //Straight forward 1 so the target must be empty
            if (dc == 0 && dr == dir) {
                boolean result = target == null;
                if(result){
                    return MoveTypes.TRUE;
                } else {
                    return MoveTypes.FALSE;
                }
            }

            //Straight forward 2 only from the start row
            //Both squares must be empty
            if (dc == 0 && dr == 2 * dir && fromRow == startRow) {
                boolean result =  target == null && board.getPiece(fromRow + dir, fromCol) == null;
                if(result){
                    return MoveTypes.TRUE;
                } else {
                    return MoveTypes.FALSE;
                }
            }

            //Diagonal 1 only if capturing an enemy
            if (dc == 1 && dr == dir) {
                Piece target2 = board.getPiece(toRow - dir, toCol);

                // en passant

                if(target2 != null && !target2.getColor().equals(color) && target2.getRank() == Rank.PAWN && target2.getMoveCount() == 1 && fromRow == startRow + 3 * dir){
                    if(board.turnCount - target2.turnFirstMoved <= 1){
                        return MoveTypes.ENPASSANT;
                    }
                }

                boolean result = target != null && !target.getColor().equals(color);
                if(result){
                    return MoveTypes.TRUE;
                } else {
                    return MoveTypes.FALSE;
                }
            }
        } else {
            if (dc == 1 && dr == dir) {
                return MoveTypes.TRUE;
            }
        }
        return MoveTypes.FALSE;
    }
}
