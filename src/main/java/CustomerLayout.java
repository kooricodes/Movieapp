import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class CustomerLayout extends Application {

    @Override
    public void start(Stage stage) {
        // Step 1: Create Labels for Name, Phone, and Email [cite: 105, 107, 109]
        Text nameLabel = new Text("Name:");
        Text phoneLabel = new Text("Phone:");
        Text emailLabel = new Text("Email:");
        Text registeredLabel = new Text("Registered:"); // [cite: 110]

        // Step 2: Create TextFields for data entry
        TextField nameField = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();

        // Step 3: Create ComboBox for Registered customers [cite: 110]
        ComboBox<String> registeredCombo = new ComboBox<>();

        // Step 4: Create Buttons [cite: 111, 112]
        Button saveButton = new Button("Save Customer");
        Button removeButton = new Button("Remove Customer");

        // Step 5: Creating the Grid Pane [cite: 31]
        GridPane gridPane = new GridPane();
        gridPane.setMinSize(600, 400); // [cite: 34]
        gridPane.setPadding(new Insets(10, 10, 10, 10)); // [cite: 36]
        gridPane.setVgap(10); // [cite: 38]
        gridPane.setHgap(10); // [cite: 39]
        gridPane.setAlignment(Pos.CENTER); // [cite: 42]

        // Step 6: Arrange nodes in the grid [cite: 43]
        // Column 0 is for Labels, Column 1 is for Inputs/Buttons
        gridPane.add(nameLabel, 0, 0);
        gridPane.add(nameField, 1, 0);

        gridPane.add(phoneLabel, 0, 1);
        gridPane.add(phoneField, 1, 1);

        gridPane.add(emailLabel, 0, 2);
        gridPane.add(emailField, 1, 2);

        gridPane.add(saveButton, 1, 3);

        gridPane.add(registeredLabel, 0, 4);
        gridPane.add(registeredCombo, 1, 4);

        gridPane.add(removeButton, 1, 5);

        // Step 7: Styling (matching the "better look" requirement) [cite: 3, 55]
        String buttonStyle = "-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size: 13pt;";
        saveButton.setStyle(buttonStyle);
        removeButton.setStyle(buttonStyle);

        String textStyle = "-fx-font: normal bold 20px 'serif';";
        nameLabel.setStyle(textStyle);
        phoneLabel.setStyle(textStyle);
        emailLabel.setStyle(textStyle);
        registeredLabel.setStyle(textStyle);

        gridPane.setStyle("-fx-background-color: BEIGE;"); // [cite: 56]

        // Step 8: Preparing the scene and stage [cite: 60, 65]
        Scene scene = new Scene(gridPane);
        stage.setTitle("Video Library System - Customers"); // [cite: 74]
        stage.setScene(scene); // [cite: 75]
        stage.show(); // [cite: 76]
    }

    public static void main(String[] args) {
        launch(args); // [cite: 81]
    }
}