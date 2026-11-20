public class King extends Piece {
    public King(String color, int row, int col) {
        super(color, row, col);
        rank = Rank.KING;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}