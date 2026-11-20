public class Board {
    private Piece[][] squares = new Piece[8][8];
    // -1 means nothing selected
    private int selectedRow = -1;
    private int selectedCol = -1;


    public Board() {
        setup();
    }

    private void setup() {
        //This is like the sequence of chess's starting back row
        String backRow = "RNBQKBNR";

        for (int col = 0; col < 8; col++) {
            //These are the back rows
            squares[0][col] = makePiece(backRow.charAt(col), "black");
            squares[7][col] = makePiece(backRow.charAt(col), "white");

            //These are the pawns
            squares[1][col] = new Pawn("black");
            squares[6][col] = new Pawn("white");
        }
        //Rows 2-5 stay emtpy because thats how chess starts
    }


    private Piece makePiece(char type, String color) {
        switch (type) {
            case 'R': return new Rook(color);
            case 'N': return new Knight(color);
            case 'B': return new Bishop(color);
            case 'Q': return new Queen(color);
            case 'K': return new King(color);
            default: return null;
        }
    }

    public Piece getPiece(int row, int col) {
        return squares[row][col];
    }
    
    //Returns true if (row, col) is now selected, false if it was deselected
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

}