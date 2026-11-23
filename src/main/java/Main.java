/* We should def make it so when you click on a piece it shows you all the moves you can 
make because that is so helpful and would make stuff easier to understand */

// ./mvnw javafx:run; <-- Use this in terminal to compile and run using Maven

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.input.MouseButton;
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

                //Draw the starting piece on this tile because tile handles the image now
                tile.setPiece(board.getPiece(row, col), TILE * IMAGE_SIZE_MULTIPLIER);

                tile.setOnMouseClicked(e -> {
                    if (e.getButton() != MouseButton.PRIMARY) return;
                    int r = tile.getRow();
                    int c = tile.getCol();
                    int selR = board.getSelectedRow();
                    int selC = board.getSelectedCol();

                    //If something is already selected try to move it to the clicked tile
                    if (selR != -1) {
                        tiles[selR][selC].setColor(Tile.TileColor.BASE);
                        Piece selected = board.getPiece(selR, selC);
                        if (selected.canMove(board, selR, selC, r, c)) {
                            board.movePiece(selR, selC, r, c);
                            board.clearSelection();
                            //Redraw only the two tiles that changed
                            tiles[selR][selC].setPiece(null, TILE * IMAGE_SIZE_MULTIPLIER);
                            tiles[r][c].setPiece(board.getPiece(r, c), TILE * IMAGE_SIZE_MULTIPLIER);
                        }
                        // resets color of "valid" tiles
                        for (int x = 0; x < tiles.length; x++) {
                            for (int y = 0; y < tiles[0].length; y++) {
                                if(tiles[x][y].currentColor == Tile.TileColor.VALID){
                                    tiles[x][y].setColor(Tile.TileColor.BASE);
                                }
                            }
                        }
                    }

                    //Only let the player pick up their own pieces on their turn
                    Piece clicked = board.getPiece(r, c);
                    if (clicked == null || !clicked.getColor().equals(board.getTurn())) {
                        board.clearSelection();
                        return;
                    }
                    if (board.select(r, c)) {

                        tile.setColor(Tile.TileColor.HIGHLIGHTED);

                        // sets color of all "valid" tiles, basically where the piece can move
                        clicked.checkMoves(board);
                        boolean[][] validMoves = clicked.getValidMoves();
                        for (int x = 0; x < tiles.length; x++) {
                            for (int y = 0; y < tiles[0].length; y++) {
                                if(validMoves[x][y]){
                                   if(tiles[x][x].currentColor != Tile.TileColor.HIGHLIGHTED){
                                        tiles[x][y].setColor(Tile.TileColor.VALID);
                                   }
                                }
                            }
                        }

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