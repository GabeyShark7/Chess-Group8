public class Bishop extends Piece {
    public Bishop(String color) {
        super(color);
    }

    @Override
    public boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        return false;
    }
}