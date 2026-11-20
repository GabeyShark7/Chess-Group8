public class Rook extends Piece {
    public Rook(String color, int row, int col) {
        super(color, row, col);
        rank = Rank.ROOK;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}