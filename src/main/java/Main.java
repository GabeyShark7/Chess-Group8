import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Main extends Application {
    //Found out this is a good size for a square
    private static final int TILE = 80;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        
        //Chess is an 8x8 grid
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                //MUST BE SAME X-SIZE AND Y-SIZE TO FORM A SQUARE FROM RECTANGLE
                Rectangle square = new Rectangle(TILE, TILE);

                if ((row + col) % 2 == 0) {
                    square.setFill(Color.WHITE);
                } else {
                    square.setFill(Color.BLACK);
                }

                grid.add(square, col, row);
            }
        }

        stage.setScene(new Scene(grid));
        stage.setTitle("Chess");
        stage.show();
    }
}