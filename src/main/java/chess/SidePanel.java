package chess;

import javafx.geometry.Insets;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class SidePanel extends VBox {
    //Top half
    private final VBox blackSide = new VBox(7);
    //Bottom half
    private final VBox whiteSide = new VBox(7);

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
    }
}