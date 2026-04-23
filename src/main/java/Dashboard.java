import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Dashboard extends Application {

    @Override
    public void start(Stage stage) {
        // Create title
        Text titleText = new Text("Movie Library System");
        titleText.setFont(new Font(40));
        titleText.setStyle("-fx-font:bold;");

        // Create navigation buttons
        Button moviesButton = new Button("Movies");
        Button customersButton = new Button("Customers");
        Button rentalsButton = new Button("Rentals");

        // Style buttons
        String buttonStyle = "-fx-background-color:darkslateblue;-fx-text-fill:white;-fx-font-size:16pt;-fx-padding:20px;-fx-min-width:200px;";
        moviesButton.setStyle(buttonStyle);
        customersButton.setStyle(buttonStyle);
        rentalsButton.setStyle(buttonStyle);

        // Set button actions
        moviesButton.setOnAction(e -> openMoviesPage());
        customersButton.setOnAction(e -> openCustomersPage());
        rentalsButton.setOnAction(e -> openRentalsPage());

        // Create layout
        VBox vbox = new VBox(30);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(40));
        vbox.setStyle("-fx-background-color:BEIGE;");
        vbox.getChildren().addAll(titleText, moviesButton, customersButton, rentalsButton);

        // Create scene and stage
        Scene scene = new Scene(vbox, 600, 500);
        stage.setTitle("Movie Library System - Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    private void openMoviesPage() {
        Stage movieStage = new Stage();
        try {
            HelloApplication app = new HelloApplication();
            app.start(movieStage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void openCustomersPage() {
        Stage customerStage = new Stage();
        try {
            CustomerLayout app = new CustomerLayout();
            app.start(customerStage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void openRentalsPage() {
        Stage rentalStage = new Stage();
        try {
            RentalApp app = new RentalApp();
            app.start(rentalStage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
