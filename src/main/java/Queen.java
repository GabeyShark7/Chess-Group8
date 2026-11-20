public class Queen extends Piece {
    public Queen(String color) {
        super(color);
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}