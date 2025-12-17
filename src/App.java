import javafx.application.Application;
import javafx.stage.Stage;
import ui.MainWindow;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        MainWindow mainWindow = new MainWindow(stage);
        mainWindow.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}