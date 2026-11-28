package chess;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.ImageView;
import javafx.scene.effect.DropShadow;

public class Tile extends StackPane {
    private final int row;
    private final int col;
    private final Rectangle square;
    private final Color baseColor;
    private final Board board;
    public enum TileColor{
        BASE,
        HIGHLIGHTED,
        VALID
    }
    public TileColor currentColor = TileColor.BASE;
    private Piece piece;
    private ImageView view;

    public Tile(int row, int col, int size, Board board) {
        this.row = row;
        this.col = col;
        this.board = board;
        square = new Rectangle(size, size);
        if ((row + col) % 2 == 0) {
            //Web is able to do hex code so lets keep the .web
            baseColor = Color.web("#a11111");
        } else {
            //Web is able to do hex code so lets keep the .web
            baseColor = Color.web("#ebdcb4");
        }
        square.setFill(baseColor);
        getChildren().add(square);
    }

    //Wipes whatever image was on this tile and draws the new piece or nothing if null
    public void setPiece(Piece piece, double imageSize) {
        this.piece = piece;
        this.view = null;
        getChildren().setAll(square);
        if (piece != null && piece.getImage() != null) {
            view = new ImageView(piece.getImage());
            view.setFitWidth(imageSize);
            view.setFitHeight(imageSize);
            view.setPreserveRatio(true);
            getChildren().add(view);
        }
        //Added this for glow around the image
        updateGlow();
    }

    //Pick enum for color fill
    public void setColor(TileColor color) {
        currentColor = color;
        switch (color) {
            case TileColor.BASE:
                square.setFill(baseColor);
                break;
            case TileColor.HIGHLIGHTED:
                square.setFill(Color.web("#440a0a"));
                break;
            case TileColor.VALID:
                //Added this for just better vision and if we want to chnage highlight color for each in the future
                if (board.getTurn() == Piece.PieceColor.WHITE) {
                    square.setFill(baseColor.interpolate(Color.web("#333333"), 0.6));
                } else {
                    square.setFill(baseColor.interpolate(Color.web("#333333"), 0.6));
                }
                break;
            default:
                break;
        }
    }

    //Glows the piece if its that colors turn
    public void updateGlow() {
        if (view == null) return;
        if (piece.getColor() == board.getTurn()) {
            DropShadow glow = new DropShadow(15, Color.web("#ff0000"));
            glow.setSpread(0.3);
            view.setEffect(glow);
        } else {
            view.setEffect(null);
        }
    }

    public int getRow() { 
        return row; 
    }
    public int getCol() { 
        return col; 
    }
}