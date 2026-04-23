import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class RentalApp extends Application {

    private final ChoiceBox<String> borrowedCheck = new ChoiceBox<>();
    private final ChoiceBox<String> customerCheck = new ChoiceBox<>();
    private final ChoiceBox<String> genreCheck = new ChoiceBox<>();
    private final ChoiceBox<String> moviesCheck = new ChoiceBox<>();
    private final ChoiceBox<String> returnedCheck = new ChoiceBox<>();
    private final Button returnMoviebtn = new Button("Return movie");
    private final Button saveRentalbtn = new Button("Save Rental");

    private final ObservableList<String> borrowedMovies = FXCollections.observableArrayList();
    private final ObservableList<String> returnedMovies = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        initialize();

        GridPane root = buildLayout();
        Scene scene = new Scene(root, 487, 377);

        stage.setTitle("Rental");
        stage.setScene(scene);
        stage.show();
    }

    private void initialize() {
        customerCheck.setItems(FXCollections.observableArrayList());

        genreCheck.setItems(FXCollections.observableArrayList());

        moviesCheck.setItems(FXCollections.observableArrayList());

        borrowedCheck.setItems(borrowedMovies);
        returnedCheck.setItems(returnedMovies);

        saveRentalbtn.setOnAction(event -> handlesaveRentalbtn());
        returnMoviebtn.setOnAction(event -> handlereturnMoviebtn());
    }

    private GridPane buildLayout() {
        GridPane grid = new GridPane();
        grid.setMinSize(600, 400);
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setAlignment(javafx.geometry.Pos.CENTER);
        grid.setStyle("-fx-background-color:BEIGE;");

        Label customerLabel = createLabel("Customer:");
        Label genreLabel = createLabel("Genre:");
        Label moviesLabel = createLabel("Movies:");
        Label borrowedLabel = createLabel("Borrowed:");
        Label returnedLabel = createLabel("Returned:");

        styleChoiceBox(customerCheck);
        styleChoiceBox(genreCheck);
        styleChoiceBox(moviesCheck);
        styleChoiceBox(borrowedCheck);
        styleChoiceBox(returnedCheck);

        String buttonStyle = "-fx-background-color:darkslateblue;-fx-text-fill:white;-fx-font-size:13pt;";
        saveRentalbtn.setStyle(buttonStyle);
        returnMoviebtn.setStyle(buttonStyle);

        grid.add(customerLabel, 0, 0);
        grid.add(customerCheck, 1, 0);
        grid.add(genreLabel, 0, 1);
        grid.add(genreCheck, 1, 1);
        grid.add(moviesLabel, 0, 2);
        grid.add(moviesCheck, 1, 2);
        grid.add(saveRentalbtn, 1, 3);
        grid.add(borrowedLabel, 0, 4);
        grid.add(borrowedCheck, 1, 4);
        grid.add(returnMoviebtn, 1, 5);
        grid.add(returnedLabel, 0, 6);
        grid.add(returnedCheck, 1, 6);

        return grid;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setFont(new Font(20));
        label.setStyle("-fx-font:normal bold 20px 'serif';");
        return label;
    }

    private void styleChoiceBox(ChoiceBox<String> choiceBox) {
        choiceBox.setPrefWidth(200);
    }

    private void handlereturnMoviebtn() {
        String selected = borrowedCheck.getValue();
        if (selected != null) {
            borrowedMovies.remove(selected);
            returnedMovies.add(selected);
            borrowedCheck.setValue(null);
            returnedCheck.setValue(selected);
        } else {
            System.out.println("Select a borrowed movie.");
        }
    }

    private void handlesaveRentalbtn() {
        String customer = customerCheck.getValue();
        String genre = genreCheck.getValue();
        String movie = moviesCheck.getValue();

        if (customer == null || genre == null || movie == null) {
            System.out.println("Please fill in all fields.");
            return;
        }

        String rental = customer + " - " + genre + " - " + movie;
        borrowedMovies.add(rental);
        borrowedCheck.setValue(rental);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
