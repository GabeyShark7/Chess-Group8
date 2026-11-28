package chess;

public class Pawn extends Piece {
    public Pawn(PieceColor color, int row, int col) {
        super(color, row, col);
        rank = Rank.PAWN;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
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
                return target == null;
            }

            //Straight forward 2 only from the start row
            //Both squares must be empty
            if (dc == 0 && dr == 2 * dir && fromRow == startRow) {
                return target == null && board.getPiece(fromRow + dir, fromCol) == null;
            }

            //Diagonal 1 only if capturing an enemy
            if (dc == 1 && dr == dir) {
                return target != null && !target.getColor().equals(color);
            }
        } else {
            if (dc == 1 && dr == dir) {
                return true;
            }
        }
        return false;
    }
}
