package chess;//Dont delete these or the images wont work
import javafx.scene.image.Image;
import java.io.InputStream;

public abstract class Piece {
    //When color is "white" the player is white
    //When color is "black" the player is black
    public enum PieceColor{
        WHITE,
        BLACK
    }
    protected enum PieceColorOpposite{
        BLACK,
        WHITE
    }
    //protected String color;
    protected PieceColor color;
    protected PieceColorOpposite colorOpposite;
    protected Image image;
    public enum Rank{
        PAWN,
        KNIGHT,
        BISHOP,
        ROOK,
        QUEEN,
        KING,
        NULL
    }
    protected Rank rank = Rank.NULL;
    protected int moveCount = 0;
    protected int row;
    protected int col;
    public enum MoveTypes{
        TRUE,
        FALSE,
        ENPASSANT,
        CASTLE,
        CASLTEQUEENS
    }
    public MoveTypes[][] validMoves;
    public int turnFirstMoved = -1;

    public Piece (PieceColor color, int row, int col) {
        this.color = color;
        this.row = row;
        this.col = col;
        this.colorOpposite = PieceColorOpposite.values()[color.ordinal()];
        setImage();
    }

    //So each piece will be able to set an image extended from the piece class
    protected void setImage() {
        /*This basically translates the class name to match the naming of the image
        So look carefully when naming an image if you make a new one*/
        String name = getClass().getSimpleName().toLowerCase();
        //Images must be named like this and in this path in order to display properly
        String path = "/images/" + name + "_" + color + ".png";

        //Read the image files raw bytes
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            image = new Image(stream);
        } else {
            //This will say the exact need path
            System.out.println("Missing image: " + path);
        }
    } 

    //Every piece type MUST write its own version of this
    public abstract MoveTypes canMove(Board board, int fromRow, int fromCol, int toRow, int toCol);


    // Shared helper and is true if the target square is empty or has an enemy
    protected boolean isEmptyOrEnemy(Board board, int row, int col) {
        Piece target = board.getPiece(row, col);
        return target == null || !target.getColor().equals(color) ;
    }

    //This checks if a pathway is clear
    //ONLY call this for straight or diagonal moves like a rook or bishop or queen
    //Check the move shape FIRST with && or it will walk off the board and crash
    //It only checks the squares in between not the end square but we can use isEmptyOrEnemy for that
    protected boolean isPathClear(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        //Signum returns 1 for positive or -1 for negative or 0 for zero
        int stepR = Integer.signum(toRow - fromRow);
        int stepC = Integer.signum(toCol - fromCol);
        int r = fromRow + stepR;
        int c = fromCol + stepC;
        while (r != toRow || c != toCol) {
            if (board.getPiece(r, c) != null) {
                return false;
            }
            r += stepR;
            c += stepC;
        }
        return true;
    }

    //Whenever a piece moves this is what needs to be called
    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
        moveCount++;
    }

    //Pretty self explanatory
    public Image getImage() {
        return image;
    }

    //Also pretty self explanatory
    public PieceColor getColor() {
        return color;
    }

    public Rank getRank(){
        return rank;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public int getMoveCount(){
        return moveCount;
    }

    public void checkMoves(Board board){
        int sideLength = board.sideLength;
        validMoves = new MoveTypes[sideLength][sideLength];
        for (int boardRow = 0; boardRow < sideLength; boardRow++) {
            for (int boardCol = 0; boardCol < sideLength; boardCol++) {
                validMoves[boardRow][boardCol] = board.isLegalMove(row, col, boardRow, boardCol);
            }
        }
    }

    public MoveTypes[][] getValidMoves(){
        return validMoves;
    }


    protected boolean preventDiscoveredAttack(Board board){
        return false;
    }

    @Override
    public String toString(){
        if(rank != null){
            switch(rank) {
                case PAWN: return "P";
                case KNIGHT: return "N";
                case BISHOP: return "B";
                case ROOK: return "R";
                case QUEEN: return "Q";
                case KING: return "K";
                default: return "_";
            }
        } else {
            return "_";
        }
    }

}