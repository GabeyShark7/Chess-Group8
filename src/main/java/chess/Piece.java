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
    public boolean[][] validMoves;

    public Piece (PieceColor color, int row, int col) {
        this.color = color;
        this.row = row;
        this.col = col;
        this.colorOpposite = PieceColorOpposite.values()[color.ordinal()];
        System.out.println(color.ordinal());
        System.out.println(colorOpposite.ordinal());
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
    public abstract boolean canMove(Board board, int fromRow, int fromCol, int toRow, int toCol);


    // Shared helper and is true if the target square is empty or has an enemy
    protected boolean isEmptyOrEnemy(Board board, int row, int col) {
        Piece target = board.getPiece(row, col);
        return target == null || !target.getColor().equals(color) ;
    }

    //This checks if a pathway is clear
    //ONLY call this for straight or diagonal moves like a rook or bishop or queen
    //Check the move shape FIRST with && or it will walk off the board and crash
    //It only checks the squares in between not the end square but we can use isEmptyOrEnemy for that

    // The enemy king counts as an empty space for this method
    //     expected bug of "moving through" enemy king will never happen due to
    //     game ending before the situation arises
    protected boolean isPathClear(Board board, int fromRow, int fromCol, int toRow, int toCol) {
        //Signum returns 1 for positive or -1 for negative or 0 for zero
        int stepR = Integer.signum(toRow - fromRow);
        int stepC = Integer.signum(toCol - fromCol);
        int r = fromRow + stepR;
        int c = fromCol + stepC;
        while (r != toRow || c != toCol) {
            Piece p = board.getPiece(r,c);
            if (p != null) {
                // if p is a piece, but is not the enemy king, its not empty
                if(!(p.getRank() == Rank.KING && p.getColor() != color)){
                    return false;
                }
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

    public void checkMoves(Board board, boolean isAttack){
        if(rank == Rank.PAWN && isAttack){
            int sideLength = board.sideLength;
            validMoves = new boolean[sideLength][sideLength];
            for (int boardRow = 0; boardRow < sideLength; boardRow++) {
                for (int boardCol = 0; boardCol < sideLength; boardCol++) {
                    validMoves[boardRow][boardCol] = canMove(board, row, col, boardRow, boardCol);
                }
            }
        } else {
            int sideLength = board.sideLength;
            validMoves = new boolean[sideLength][sideLength];
            for (int boardRow = 0; boardRow < sideLength; boardRow++) {
                for (int boardCol = 0; boardCol < sideLength; boardCol++) {
                    validMoves[boardRow][boardCol] = canMove(board, row, col, boardRow, boardCol);
                }
            }
        }
    }

    public void checkMoves(Board board){
        checkMoves(board, false);
    }

    public boolean[][] getValidMoves(){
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