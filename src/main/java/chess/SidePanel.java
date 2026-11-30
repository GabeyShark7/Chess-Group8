package chess;

import javafx.geometry.Insets;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.image.ImageView;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import java.util.function.Consumer;

public class SidePanel extends VBox {
    private final FlowPane blackSide = new FlowPane(6, 6);
    private final FlowPane whiteSide = new FlowPane(6, 6);

     private final Region line = new Region();

    //Setting up the side panel system
    public SidePanel(int width, int height) {
        setPrefSize(width, height);
        setMinWidth(width);
        setMaxWidth(width);
        setStyle("-fx-background-image: url('/images/wood_texture.png'); -fx-border-color: #3b2412; -fx-border-width: 8px;");

        blackSide.setPadding(new Insets(14));
        whiteSide.setPadding(new Insets(14));
        //Both halves share space
        VBox.setVgrow(blackSide, Priority.ALWAYS);
        VBox.setVgrow(whiteSide, Priority.ALWAYS);

        //This is to draw that horizzontal line
        line.setMinHeight(8);
        line.setPrefHeight(8);
        line.setStyle("-fx-background-color: #3b2412;");

        getChildren().addAll(blackSide, line, whiteSide);
    }

    //Thius shows the 4 promotion choices in the middle of the panel
    //onPick gets called with whatever piece the player clicks
    public void showPromotion(Piece.PieceColor color, Consumer<Piece.Rank> onPick) {
        Label title = new Label("Promote to");
        title.setStyle("-fx-text-fill: #fdfc9e; -fx-font-size: 25px; -fx-font-weight: bold;");

        //Temporary pieces just to borrow their images in the right color
        Piece[] options = {
            new Queen(color, 0, 0), new Rook(color, 0, 0),
            new Bishop(color, 0, 0), new Knight(color, 0, 0)
        };

        //2x2 grid so it fits the 200px panel
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        for (int i = 0; i < options.length; i++) {
            Piece option = options[i];
            ImageView icon = new ImageView(option.getImage());
            icon.setFitWidth(56);
            icon.setFitHeight(56);
            icon.setPreserveRatio(true);
            icon.setCursor(Cursor.HAND);
            icon.setOnMouseEntered(e -> icon.setScaleX(1.15));
            icon.setOnMouseEntered(e -> { icon.setScaleX(1.15); icon.setScaleY(1.15); });
            icon.setOnMouseExited(e -> { icon.setScaleX(1.0); icon.setScaleY(1.0); });
            icon.setOnMouseClicked(e -> onPick.accept(option.getRank()));
            grid.add(icon, i % 2, i / 2);
        }

        VBox promoBox = new VBox(8, title, grid);
        promoBox.setAlignment(Pos.CENTER);
        promoBox.setPadding(new Insets(10));
        //Keep as -fx-border-width: 8px 0 8px 0 because if the left and right boarders have stroke it looks weird
        promoBox.setStyle("-fx-background-color: #a52323; -fx-border-color: #3b2412; -fx-border-width: 8px 0 8px 0");

        //Replace the divider line with the picker
        getChildren().set(1, promoBox);
    }

    //Puts the divider line back
    public void showGameOver(String message, Runnable onNewGame) {
        Label title = new Label(message);
        title.setStyle("-fx-text-fill: #f3e2c3; -fx-font-size: 13px; -fx-font-weight: bold;");
        title.setWrapText(true);

        Button newGame = new Button("New Game");
        newGame.setOnAction(e -> onNewGame.run());
        String normal = "-fx-background-color: #f3e2c3; -fx-text-fill: #3b2412; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 18; -fx-cursor: hand;";
        String hover  = "-fx-background-color: #ffd98a; -fx-text-fill: #3b2412; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 18; -fx-cursor: hand;";
        newGame.setStyle(normal);
        newGame.setOnMouseEntered(e -> newGame.setStyle(hover));
        newGame.setOnMouseExited(e -> newGame.setStyle(normal));

        VBox box = new VBox(10, title, newGame);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(12));
        box.setStyle("-fx-background-color: #3b2412;");
        getChildren().set(1, box);
    }

    public void hidePromotion() {
        getChildren().set(1, line);
    }

    //Call after each move
    //This will be done in the future to add piece images to each panel side
    public void update(Board board) {
        blackSide.getChildren().clear();
        whiteSide.getChildren().clear();
        for (Piece p : board.getCaptured()) {
            ImageView icon = new ImageView(p.getImage());
            icon.setFitWidth(32);
            icon.setFitHeight(32);
            icon.setPreserveRatio(true);
            if (p.getColor() == Piece.PieceColor.BLACK) {
                blackSide.getChildren().add(icon);
            } else {
                whiteSide.getChildren().add(icon);
            }
        }
    }
}