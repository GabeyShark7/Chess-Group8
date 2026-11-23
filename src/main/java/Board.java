public class Board {
    public int sideLength = 8;
    private Piece[][] squares = new Piece[sideLength][sideLength];
    // -1 means nothing selected
    private int selectedRow = -1;
    private int selectedCol = -1;
    private int pieceCount = 32;
    public Piece[] pieceList = new Piece[pieceCount];


    public Board() {
        setup();
    }

    private void setup() {
        //This is like the sequence of chess's starting back row
        String backRow = "RNBQKBNR";

        for (int col = 0; col < 8; col++) {
            //These are the back rows
            makePiece(backRow.charAt(col), "black", 0, col);
            makePiece(backRow.charAt(col), "white", 7, col);

            //These are the pawns
            makePiece('P',"black",1,col);
            makePiece('P',"white",6,col);
        }
        //Rows 2-5 stay emtpy because thats how chess starts
    }

    private void makePiece(char type, String color, int row, int col) {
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
    private String turn = "white";

    public String getTurn() {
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
        turn = turn.equals("white") ? "black" : "white";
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