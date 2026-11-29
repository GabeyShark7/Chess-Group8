package chess;

import javafx.geometry.Insets;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.image.ImageView;

public class SidePanel extends VBox {
    private final FlowPane blackSide = new FlowPane(6, 6);
    private final FlowPane whiteSide = new FlowPane(6, 6);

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
        Region line = new Region();
        line.setMinHeight(8);
        line.setPrefHeight(8);
        line.setStyle("-fx-background-color: #3b2412;");

        getChildren().addAll(blackSide, line, whiteSide);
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