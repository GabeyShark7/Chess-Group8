/* We should def make it so when you click on a piece it shows you all the moves you can 
make because that is so helpful and would make stuff easier to understand */

// ./mvnw javafx:run; <-- Use this in terminal to compile and run using Maven

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.input.MouseButton;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Main extends Application {
    //Each row is a hard 8 count
    private static final int BOARD_SIZE = 8;
    //Found out this is a good size for a square
    private static final int TILE = 85;
    //This is easier to understand than a random factor
    private static final double IMAGE_SIZE_MULTIPLIER = 0.8;
    private Tile[][] tiles = new Tile[BOARD_SIZE][BOARD_SIZE];

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        //Make the actual preset board pieces and grid
        GridPane grid = new GridPane();
        //This sets a little padding for later use of showing knocked chess pieces and turn
        grid.setPadding(new Insets(0, 200, 0, 0));
        Board board = new Board();

        //Chess is an 8x8 grid
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Tile tile = new Tile(row, col, TILE);
                tiles[row][col] = tile;

                Piece piece = board.getPiece(row, col);
                //Checl whether the piece and image actually exists
                if (piece != null && piece.getImage() != null) {
                    ImageView view = new ImageView(piece.getImage());
                    view.setFitWidth(TILE * IMAGE_SIZE_MULTIPLIER);
                    view.setFitHeight(TILE * IMAGE_SIZE_MULTIPLIER);
                    view.setPreserveRatio(true);
                    tile.getChildren().add(view);
                }

                tile.setOnMouseClicked(e -> {
                    if (e.getButton() != MouseButton.PRIMARY) return;

                    if (board.getSelectedRow() != -1) {
                        tiles[board.getSelectedRow()][board.getSelectedCol()].setHighlighted(false);
                    }
                    if (board.select(tile.getRow(), tile.getCol())) {
                        tile.setHighlighted(true);
                    }
                });

                //Everything we want to display
                grid.add(tile, col, row);
            }
        }

        //JavaFXs version of setting the scene
        stage.setScene(new Scene(grid, 880, 680));
        //We can name it something different but we should just stick to chess right now
        //Its kinda generic
        stage.setTitle("Chess");
        //Show everything
        stage.show();
    }
}