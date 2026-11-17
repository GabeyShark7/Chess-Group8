/* We should def make it so when you click on a piece it shows you all the moves you can 
make because that is so helpful and would make stuff easier to understand */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Main extends Application {
    //Each row is a hard 8 count
    private static final int BOARD_SIZE = 8;
    //Found out this is a good size for a square
    private static final int TILE = 85;
    //This is easier to understand than a random factor
    private static final double IMAGE_SIZE_MULTIPLIER = 0.8;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        //Make the actual preset board pieces and grid
        GridPane grid = new GridPane();
        Board board = new Board();

        //Chess is an 8x8 grid
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                //MUST BE SAME X-SIZE AND Y-SIZE TO FORM A SQUARE FROM RECTANGLE
                Rectangle square = new Rectangle(TILE, TILE);

                if ((row + col) % 2 == 0) {
                    //Web is able to do hex code so lets keep the .web
                    square.setFill(Color.web("#a11111"));
                } else {
                    //Web is able to do hex code so lets keep the .web
                    square.setFill(Color.web("#ebdcb4"));
                }

                /*This is kinda like stacking cards so we can put the images on top of
                the grid sqaures and thankfully it auto centers each child*/
                StackPane cell = new StackPane(square);

                Piece piece = board.getPiece(row, col);
                //Checl whether the piece and image actually exists
                if (piece != null && piece.getImage() != null) {
                    ImageView view = new ImageView(piece.getImage());
                    //Fit the images onto the tiles
                    view.setFitWidth(TILE * IMAGE_SIZE_MULTIPLIER);
                    view.setFitHeight(TILE * IMAGE_SIZE_MULTIPLIER);
                    //Dont remove this it causes the image to look weird if we change the sizing wrong
                    view.setPreserveRatio(true);
                    cell.getChildren().add(view);
                }

                //Everything we want to display
                grid.add(cell, col, row);
            }
        }

        //JavaFXs version of setting the scene
        stage.setScene(new Scene(grid));
        //We can name it something different but we should just stick to chess right now
        //Its kinda generic
        stage.setTitle("Chess");
        //Show everything
        stage.show();
    }
}