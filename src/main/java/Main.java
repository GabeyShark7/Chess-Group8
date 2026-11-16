import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Knight k1 = new Knight("white");
        stage.setScene(new Scene(new Label("There's one " + k1.color + " knight piece made."), 300, 100));
        stage.setTitle("Chess");
        stage.show();
    }
}