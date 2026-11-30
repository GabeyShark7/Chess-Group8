package chess;
// ./mvnw javafx:run; <-- Use this in terminal to compile and run using Maven IN THE WORKING "Chess" DIRECTORY

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {
    //Each row is a hard 8 count
    private static final int BOARD_SIZE = 8;
    //Found out this is a good size for a square
    private static final int TILE = 85;
    //This is easier to understand than a random factor
    private static final double IMAGE_SIZE_MULTIPLIER = 0.8;
    private Tile[][] tiles = new Tile[BOARD_SIZE][BOARD_SIZE];
    private boolean promoting = false;
    private boolean gameOver = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        //Make the actual preset board pieces and grid
        GridPane grid = new GridPane();
        Board board = new Board();
        SidePanel side = new SidePanel(200, BOARD_SIZE * TILE);
        side.update(board);

        // For playing sounds
        AudioPlayer sfx = new AudioPlayer();

        //Chess is an 8x8 grid
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Tile tile = new Tile(row, col, TILE, board);
                tiles[row][col] = tile;

                //Draw the starting piece on this tile because tile handles the image now
                tile.setPiece(board.getPiece(row, col), TILE * IMAGE_SIZE_MULTIPLIER);

                tile.setOnMouseClicked(e -> {
                    if (e.getButton() != MouseButton.PRIMARY) return;
                    if (promoting) return;
                    if (gameOver) return;
                    int r = tile.getRow();
                    int c = tile.getCol();
                    int selR = board.getSelectedRow();
                    int selC = board.getSelectedCol();

                    //If something is already selected try to move it to the clicked tile
                    if (selR != -1) {
                        tiles[selR][selC].setColor(Tile.TileColor.BASE);

                        if (board.isLegalMove(selR, selC, r, c) != Piece.MoveTypes.FALSE) {

                            if (board.isLegalMove(selR, selC, r, c) == Piece.MoveTypes.TRUE) {
                                // Plays sounds!
                                if (board.getPiece(r, c) != null) {
                                    sfx.playSound(AudioPlayer.Sounds.CAPTURE);
                                } else {
                                    sfx.playSound(AudioPlayer.Sounds.MOVE);
                                }

                                board.movePiece(selR, selC, r, c);
                                board.clearSelection();
                                //Redraw only the two tiles that changed
                                tiles[selR][selC].setPiece(null, TILE * IMAGE_SIZE_MULTIPLIER);
                                tiles[r][c].setPiece(board.getPiece(r, c), TILE * IMAGE_SIZE_MULTIPLIER);

                                Piece moved = board.getPiece(r, c);
                                if (moved.getRank() == Piece.Rank.PAWN && (r == 0 || r == 7)) {
                                    promoting = true;
                                    side.showPromotion(moved.getColor(), rank -> {
                                        board.promote(r, c, rank);
                                        tiles[r][c].setPiece(board.getPiece(r, c), TILE * IMAGE_SIZE_MULTIPLIER);
                                        side.hidePromotion();
                                        promoting = false;
                                        afterMove(board, side);
                                    });
                                }
                            } else if (board.isLegalMove(selR, selC, r, c) == Piece.MoveTypes.ENPASSANT){
                                sfx.playSound(AudioPlayer.Sounds.CAPTURE);
                                int dir = board.enPassant(selR, selC, r, c);
                                tiles[selR][selC].setPiece(null, TILE * IMAGE_SIZE_MULTIPLIER);
                                tiles[r - dir][c].setPiece(null, TILE * IMAGE_SIZE_MULTIPLIER);
                                tiles[r][c].setPiece(board.getPiece(r, c), TILE * IMAGE_SIZE_MULTIPLIER);
                                board.clearSelection();
                            } else if (board.isLegalMove(selR, selC, r, c) == Piece.MoveTypes.CASTLE){
                                sfx.playSound(AudioPlayer.Sounds.CAPTURE);
                                board.castle(selR, selC, r, c);
                                for(int i = 0; i < tiles.length; i++){
                                    tiles[selR][i].setPiece(board.getPiece(selR, i), TILE * IMAGE_SIZE_MULTIPLIER);
                                }
                            }

                            if (!promoting) afterMove(board, side);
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
                        Piece.MoveTypes[][] validMoves = clicked.getValidMoves();
                        for (int x = 0; x < tiles.length; x++) {
                            for (int y = 0; y < tiles[0].length; y++) {
                                if(validMoves[x][y] != Piece.MoveTypes.FALSE){
                                   if(tiles[x][y].currentColor != Tile.TileColor.HIGHLIGHTED){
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
        BorderPane root = new BorderPane();
        root.setCenter(grid);
        root.setRight(side);
        stage.setScene(new Scene(root, 880, 680));
        //We can name it something different but we should just stick to chess right now
        //Its kinda generic
        stage.setTitle("Chess");
        //Title icon for Windows and Linux
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));
        //Dock icon on macOS but skipped on platforms that dont support it
        if (java.awt.Taskbar.isTaskbarSupported()) {
            java.awt.Taskbar taskbar = java.awt.Taskbar.getTaskbar();
            if (taskbar.isSupported(java.awt.Taskbar.Feature.ICON_IMAGE)) {
                taskbar.setIconImage(java.awt.Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/icon.png")));
            }
        }
        //Things break when the window is adjusted so i looked it up and this is a way to fix that
        //by making the window non-reajustable
        stage.setResizable(false);
        //Show everything
        stage.show();
    }

    private void afterMove(Board board, SidePanel side) {
        side.update(board);
        //Make glow for the pieces based off of the side
        for (int x = 0; x < BOARD_SIZE; x++) {
            for (int y = 0; y < BOARD_SIZE; y++) {
                tiles[x][y].updateGlow();
            }
        }

        // add check and checkmate and such here!

        boolean hasMoves = false;
        checkMovesLoop:
        for (int i = 0; i < board.pieceList.length; i++) {
            if(board.pieceList[i] == null){
                continue;
            }
            board.pieceList[i].checkMoves(board);
            Piece.MoveTypes[][] moves = board.pieceList[i].getValidMoves();
            if (board.pieceList[i].getColor() != board.getTurn()) {
                continue;
            }
            for (int x = 0; x < moves.length; x++) {
                for (int y = 0; y < moves[x].length; y++) {
                    if (moves[x][y] != Piece.MoveTypes.FALSE) {
                        hasMoves = true;
                        break checkMovesLoop;
                    }
                }
            }
        }


        if (!hasMoves) {
            gameOver = true;
            String message;
            if (board.isInCheck(board.getTurn())) {
                String winner = board.getTurn() == Piece.PieceColor.WHITE ? "Black" : "White";
                message = "Checkmate! " + winner + " wins";
            } else {
                message = "Stalemate";
            }
            side.showGameOver(message, () -> {
                board.reset();
                for (int x = 0; x < BOARD_SIZE; x++) {
                    for (int y = 0; y < BOARD_SIZE; y++) {
                        tiles[x][y].setPiece(board.getPiece(x, y), TILE * IMAGE_SIZE_MULTIPLIER);
                        tiles[x][y].setColor(Tile.TileColor.BASE);
                        tiles[x][y].updateGlow();
                    }
                }
                side.update(board);
                side.hidePromotion();
                gameOver = false;
            });
        }
    }
}