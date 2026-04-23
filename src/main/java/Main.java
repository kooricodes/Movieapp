import javafx.application.Application;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(javafx.stage.Stage stage) throws Exception {
        // Launch Dashboard by default
        Dashboard dashboard = new Dashboard();
        dashboard.start(stage);
    }
}
