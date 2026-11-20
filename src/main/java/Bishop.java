public class Bishop extends Piece {
    public Bishop(String color, int row, int col) {
        super(color, row, col);
        rank = Rank.BISHOP;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}