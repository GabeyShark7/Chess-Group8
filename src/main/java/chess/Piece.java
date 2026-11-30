package chess;//Dont delete these or the images wont work
import javafx.scene.image.Image;
import java.io.InputStream;

public abstract class Piece {
    public enum PieceColor{
        WHITE,
        BLACK
    }
    public enum Rank{
        PAWN,
        KNIGHT,
        BISHOP,
        ROOK,
        QUEEN,
        KING,
        NULL
    }
    public enum MoveTypes{
        TRUE,
        FALSE,
        ENPASSANT,
        CASTLE,
    }

    protected PieceColor color;
    protected Rank rank = Rank.NULL;
    public MoveTypes[][] validMoves;

    protected Image image;

    protected int moveCount = 0;
    protected int row;
    protected int col;
    public int turnFirstMoved = -1;

    /**
     * Initializes a Piece object
     * @param color Color of the piece, either WHITE or BLACK
     * @param row   row the piece is placed on
     * @param col   column the piece is placed on
     */
    public Piece (PieceColor color, int row, int col) {
        this.color = color;
        this.row = row;
        this.col = col;
        setImage();
    }

    /**
     * So each piece will be able to set an image extended from the piece class
     */
    protected void setImage() {
        /*This basically translates the class name to match the naming of the image
        So look carefully when naming an image if you make a new one*/
        String name = getClass().getSimpleName().toLowerCase();
        //Images must be named like this and in this path in order to display properly
        String path = "/images/" + name + "_" + color.toString().toLowerCase() + ".png";

        //Read the image files raw bytes
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            image = new Image(stream);
        } else {
            //This will say the exact need path
            System.out.println("Missing image: " + path);
        }
    }

    /**
     * Whenever a piece moves this is what needs to be called
     * You aren't actually setting the position of the piece (on the board)
     * You are setting the pieces memory of where it is on the board.
     *
     * @param row   Row to set position to
     * @param col   Column to set position to
     */
    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
        moveCount++;
    }

    public Image getImage() {
        return image;
    }

    public PieceColor getColor() {
        return color;
    }

    public Rank getRank(){
        return rank;
    }

    public int getMoveCount(){
        return moveCount;
    }

    public MoveTypes[][] getValidMoves(){
        return validMoves;
    }

    //Every piece type MUST write its own version of this
    /**
     * Checks if a piece on one space of the board can move to another space
     * @param board The board the piece is one
     * @param fromRow   Row the piece will move from
     * @param fromCol   Column the piece will move from
     * @param toRow Row the piece will move to
     * @param toCol Column the piece will move to
     * @return True, False, Enpassant, or Castle. Returns if the piece can move there,
     *         or if it both can and is a "special" movement
     */
    public abstract MoveTypes canMove(Board board, int fromRow, int fromCol, int toRow, int toCol);

    /**
     * Shared helper and is true if the target square is empty or has an enemy
     * @param board Board on which to check
     * @param row   Row of target square
     * @param col   Column of target square
     * @return True if target square is empty or has an anemy
     */
    protected boolean isEmptyOrEnemy(Board board, int row, int col) {
        Piece target = board.getPiece(row, col);
        return target == null || !target.getColor().equals(color) ;
    }

    //This checks if a pathway is clear
    //ONLY call this for straight or diagonal moves like a rook or bishop or queen
    //Check the move shape FIRST with && or it will walk off the board and crash
    //It only checks the squares in between not the end square but we can use isEmptyOrEnemy for that

    /**
     * Checks if a pathway is clear
     * Only check for straight OR diagonal moves
     *
     * @param board Board on which to check
     * @param fromRow   One row end of pathway
     * @param fromCol   One column end of pathway
     * @param toRow Other row end of pathway
     * @param toCol Other column end of pathway
     * @return  Boolean true if the path is clear
     */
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

    /**
     * Checks all possible moves a piece can make
     * And records them in Piece.validMoves[][]
     * @param board Board the piece is on, so it can check against.
     */
    public void checkMoves(Board board){
        int sideLength = board.sideLength;
        validMoves = new MoveTypes[sideLength][sideLength];
        for (int boardRow = 0; boardRow < sideLength; boardRow++) {
            for (int boardCol = 0; boardCol < sideLength; boardCol++) {
                validMoves[boardRow][boardCol] = board.isLegalMove(row, col, boardRow, boardCol);
            }
        }
    }
}