package chess;

public class Board {
    public int sideLength = 8;
    private Piece[][] squares = new Piece[sideLength][sideLength];
    // -1 means nothing selected
    private int selectedRow = -1;
    private int selectedCol = -1;
    private int pieceCount = 32;
    public Piece[] pieceList = new Piece[pieceCount];
    public boolean[][][] targetedSquares = new boolean[sideLength][sideLength][Piece.PieceColor.values().length];


    public Board() {
        setup();
    }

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
        //Rows 2-5 stay emtpy because thats how chess starts
        updateTargetedSquares();
    }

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

    public Piece getPiece(int row, int col) {
        return squares[row][col];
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

    public int getSelectedRow() {
        return selectedRow;
    }
    public int getSelectedCol() {
        return selectedCol;
    }

    //White always goes first in chess
    private Piece.PieceColor turn = Piece.PieceColor.WHITE;

    public Piece.PieceColor getTurn() {
        return turn;
    }

    //Unselects whatever was selected
    public void clearSelection() {
        selectedRow = -1;
        selectedCol = -1;
    }

    //Moves a piece and switches whose turn it is
    //canMove() must be checked BEFORE calling this
    //Capturing just happens by overwriting whatever was on the target square
    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        Piece p = squares[fromRow][fromCol];
        squares[toRow][toCol] = p;
        squares[fromRow][fromCol] = null;
        p.setPosition(toRow, toCol);
        turn = turn.equals(Piece.PieceColor.WHITE) ? Piece.PieceColor.BLACK : Piece.PieceColor.WHITE;
        p.checkMoves(this);
        updateTargetedSquares();
    }

    // Updates the targeted squares array.
    // [][][chess.Piece.PieceColor.WHITE] is squares white is targeting
    // [][][chess.Piece.PieceColor.BLACK] is squares black is targeting
    public void updateTargetedSquares(){

        targetedSquares = new boolean[sideLength][sideLength][Piece.PieceColor.values().length];

        for (int i = 0; i < pieceList.length; i++) {
            Piece p = pieceList[i];
            p.checkMoves(this);
            boolean[][] validMoves = p.getValidMoves();
            Piece.PieceColor color = p.getColor();

            for(int x = 0; x < targetedSquares.length; x++){
                for(int y = 0; y < targetedSquares[0].length; y++){
                    if(!targetedSquares[x][y][color.ordinal()]){
                        targetedSquares[x][y][color.ordinal()] = validMoves[x][y];
                    }
                }
            }
        }

        System.out.println(printTargetedSquares());
    }

    public String printTargetedSquares(){
        String toPrint = "";
        for(int x = 0; x < targetedSquares[0][0].length; x++){
            toPrint += targetedSquares[0][0][x];
            toPrint += "\n";
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    boolean cell = targetedSquares[row][col][x];
                    if(cell){
                        toPrint += "+";
                    } else {
                        toPrint += "_";
                    }
                    toPrint += " ";
                }
                toPrint += "\n";
            }
        }
        return toPrint;
    }

    @Override
    public String toString(){
        String toPrint = "";
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece cell = squares[row][col];
                if(cell != null){
                    toPrint += cell;
                } else {
                    toPrint += "_";
                }
                toPrint += " ";
            }
            toPrint += "\n";
        }
        return toPrint;
    }
}