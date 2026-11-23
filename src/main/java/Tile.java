import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.ImageView;

public class Tile extends StackPane {
    private final int row;
    private final int col;
    private final Rectangle square;
    private final Color baseColor;

    public Tile(int row, int col, int size) {
        this.row = row;
        this.col = col;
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
        //setAll keeps only the colored square and removes the old image
        getChildren().setAll(square);
        if (piece != null && piece.getImage() != null) {
            ImageView view = new ImageView(piece.getImage());
            view.setFitWidth(imageSize);
            view.setFitHeight(imageSize);
            //Dont remove this it causes the image to look weird if we change the sizing wrong
            view.setPreserveRatio(true);
            getChildren().add(view);
        }
    }

    //Pick either highlighted or base color
    public void setHighlighted(boolean on) {
        square.setFill(on ? Color.web("#440a0a") : baseColor);
    }

    public int getRow() { 
        return row; 
    }
    public int getCol() { 
        return col; 
    }
}