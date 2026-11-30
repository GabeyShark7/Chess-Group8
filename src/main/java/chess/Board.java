package chess;
import java.util.ArrayList;
import java.util.List;

public class Board {
    public int sideLength = 8;
    private Piece[][] squares = new Piece[sideLength][sideLength];
    // -1 means nothing selected
    private int selectedRow = -1;
    private int selectedCol = -1;
    private int pieceCount = 32;
    public Piece[] pieceList = new Piece[pieceCount];
    private final List<Piece> captured = new ArrayList<>();
    public int turnCount = 0;


    public Board() {
        setup();
    }

    /**
    Creates chess pieces and places onto board in default chess configuration
     */
    private void setup() {
        //This is like the sequence of chess's starting back row
        String backRow = "RNBQKBNR";

        for (int col = 0; col < 8; col++) {
            //These are the back rows
            makePiece(backRow.charAt(col), Piece.PieceColor.BLACK, 0, col);
            makePiece(backRow.charAt(col), Piece.PieceColor.WHITE, 7, col);

            //These are the pawns
            makePiece('P',Piece.PieceColor.BLACK,1,col);
            makePiece('P',Piece.PieceColor.WHITE,6,col);
        }
    }

    public void reset() {
        squares = new Piece[sideLength][sideLength];
        pieceList = new Piece[pieceCount];
        captured.clear();
        turnCount = 0;
        clearSelection();
        setup();
    }

    /**
     * Returns Piece at specified location on board
     * @param row   row of piece on board
     * @param col   column of piece on baord
     * @return Piece object at specified location on board
     */
    public Piece getPiece(int row, int col) {
        return squares[row][col];
    }

    public int getSelectedRow() {
        return selectedRow;
    }
    public int getSelectedCol() {
        return selectedCol;
    }

    public Piece.PieceColor getTurn() {
        if(turnCount%2==0){
            return Piece.PieceColor.WHITE;
        } else {
            return Piece.PieceColor.BLACK;
        }
    }

    /**
     * Creates a Piece object and places it on the board
     * @param type  Rank of piece to be created (Pawn, Knight, Queen, etc)
     * @param color Color of piece (White or Black)
     * @param row   Row of where piece will be placed
     * @param col   Column of where piece will be placed
     */
    private void makePiece(char type, Piece.PieceColor color, int row, int col) {
        Piece myPiece;
        switch (type) {
            case 'R': myPiece = new Rook(color, row, col); break;
            case 'N': myPiece = new Knight(color, row, col); break;
            case 'B': myPiece = new Bishop(color, row, col); break;
            case 'Q': myPiece = new Queen(color, row, col); break;
            case 'K': myPiece = new King(color, row, col); break;
            default: myPiece = new Pawn(color, row, col); break;
        }
        squares[row][col] = myPiece;
        for (int i = 0; i < pieceList.length; i++) {
            if (pieceList[i] == null) {
                pieceList[i] = myPiece;
                break;
            }
        }
    }

    //Returns true if (row, col) is now selected but false if it was deselected
    public boolean select(int row, int col) {
        if (row == selectedRow && col == selectedCol) {
            selectedRow = -1;
            selectedCol = -1;
            return false;
        }
        selectedRow = row;
        selectedCol = col;
        return true;
    }

    //Unselects whatever was selected
    public void clearSelection() {
        selectedRow = -1;
        selectedCol = -1;
    }

    /**
     * Overwrites one location on the board with data from another location,
     * and replaces data in original location with null
     * <p> isLegalMove() must be checked before calling this</p>
     *
     * @param fromRow   Row of data to be copied and removed
     * @param fromCol   Column of data to be copied and removed
     * @param toRow Row of data to be replaced
     * @param toCol Column of data to be replaced
     */
    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        Piece p = squares[fromRow][fromCol];
        Piece target = squares[toRow][toCol];
        if (target != null) {
            captured.add(target);
            for (int i = 0; i < pieceList.length; i++) {
                if (pieceList[i] == target) {
                    pieceList[i] = null;
                }
            }
        }
        squares[toRow][toCol] = p;
        squares[fromRow][fromCol] = null;
        p.setPosition(toRow, toCol);
        turnCount++;
        if (p.turnFirstMoved == -1){
            p.turnFirstMoved = turnCount;
        }
    }

    /**
     * Moves and deletes pieces in accordance with the "en passant" move in chess
     * <p> Similar to the function of movePiece(), but an additional board space will be cleared
     * with no piece replacing it</p>
     * @param fromRow   Row of data to be copied and removed
     * @param fromCol   Column of data to be copied and removed
     * @param toRow Row of data to be replaced
     * @param toCol Column of data to be replaced
     * @return Direction attribute of Pawn Piece, for redrawing tiles
     */
    public int enPassant(int fromRow, int fromCol, int toRow, int toCol){
        Piece p = squares[fromRow][fromCol];
        int dir;
        if (p.getColor().equals(Piece.PieceColor.WHITE)) {
            dir = -1;
        } else {
            dir = 1;
        }
        Piece target = squares[toRow - dir][toCol];
        captured.add(target);
        for (int i = 0; i < pieceList.length; i++) {
            if (pieceList[i] == target) {
                pieceList[i] = null;
            }
        }

        squares[toRow][toCol] = p;
        squares[fromRow][fromCol] = null;
        squares[toRow - dir][toCol] = null;
        p.setPosition(toRow, toCol);
        turnCount++;
        if (p.turnFirstMoved == -1){
            p.turnFirstMoved = turnCount;
        }
        return dir;
    }

    public void promote(int row, int col, Piece.Rank promoteTo){
        Piece p = getPiece(row, col);
        Piece.PieceColor color = p.getColor();
        for (int i = 0; i < pieceList.length; i++) {
            if (pieceList[i] == p) pieceList[i] = null;
        }
        char type;
        switch (promoteTo) {
            case ROOK:   type = 'R'; break;
            case BISHOP: type = 'B'; break;
            case KNIGHT: type = 'N'; break;
            default:     type = 'Q'; break;
        }
        makePiece(type, color, row, col);
    }

    public void castle(int fromRow, int fromCol, int toRow, int toCol){
        Piece k = squares[fromRow][fromCol];
        Piece r;
        if(toCol - fromCol > 0){
            r = squares[fromRow][7];
            squares[fromRow][7] = null;
            squares[toRow][5] = r;
            r.setPosition(toRow, 5);
        } else {
            r = squares[fromRow][0];
            squares[fromRow][0] = null;
            squares[toRow][3] = r;
            r.setPosition(toRow, 3);
        }
        squares[toRow][toCol] = k;
        squares[fromRow][fromCol] = null;
        k.setPosition(toRow, toCol);
        if (k.turnFirstMoved == -1){
            k.turnFirstMoved = turnCount;
        }
        if (r.turnFirstMoved == -1){
            r.turnFirstMoved = turnCount;
        }
        turnCount++;
    }

    public boolean isInCheck(Piece.PieceColor color) {
        //Find this colors king
        int kingR = -1, kingC = -1;
        for (int r = 0; r < sideLength; r++) {
            for (int c = 0; c < sideLength; c++) {
                Piece p = squares[r][c];
                if (p != null && p.getRank() == Piece.Rank.KING && p.getColor() == color) {
                    kingR = r;
                    kingC = c;
                }
            }
        }
        //If any enemy piece could move onto the kings square then its check
        for (int r = 0; r < sideLength; r++) {
            for (int c = 0; c < sideLength; c++) {
                Piece p = squares[r][c];
                if (p != null && p.getColor() != color && p.canMove(this, r, c, kingR, kingC) == Piece.MoveTypes.TRUE) {
                    return true;
                }
            }
        }
        return false;
    }

    public Piece.MoveTypes isLegalMove(int fromRow, int fromCol, int toRow, int toCol) {
        Piece p = squares[fromRow][fromCol];
        //No piece here so there is nothing to move
        if (p == null) return Piece.MoveTypes.FALSE;

        //Ask the piece what kind of move this is
        //We save it so we only have to ask once
        Piece.MoveTypes type = p.canMove(this, fromRow, fromCol, toRow, toCol);
        if (type == Piece.MoveTypes.FALSE) return Piece.MoveTypes.FALSE;

        //Castling has extra rules
        if (type == Piece.MoveTypes.CASTLE) {
            //You can not castle while in check
            if (isInCheck(p.getColor())) return Piece.MoveTypes.FALSE;

            //This is the square the king passes over
            int midCol = fromCol + Integer.signum(toCol - fromCol);

            //Move the king to the middle square for a second
            squares[fromRow][midCol] = p;
            squares[fromRow][fromCol] = null;
            //Check if the king is safe there
            boolean midSafe = !isInCheck(p.getColor());
            //Put the king back
            squares[fromRow][fromCol] = p;
            squares[fromRow][midCol] = null;

            //The king can not pass through check
            if (!midSafe) return Piece.MoveTypes.FALSE;
        }

        //Try the move
        Piece target = squares[toRow][toCol];
        squares[toRow][toCol] = p;
        squares[fromRow][fromCol] = null;

        boolean safe = !isInCheck(p.getColor());

        //Undo it
        squares[fromRow][fromCol] = p;
        squares[toRow][toCol] = target;
        if(safe){
            return type;
        } else {
            return Piece.MoveTypes.FALSE;
        }
    }

    //Retrieves the captured pieces
    public List<Piece> getCaptured() {
        return captured;
    }
}