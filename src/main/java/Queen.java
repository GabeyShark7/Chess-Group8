public class Queen extends Piece {
    public Queen(String color, int row, int col) {
        super(color, row, col);
        rank = Rank.QUEEN;
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}