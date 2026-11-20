public class King extends Piece {
    public King(String color) {
        super(color);
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}