import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class HelloApplication extends Application {

    private Map<String, List<String>> movieMap=new HashMap<>();

    @Override
    public void start(Stage stage) {


        Text text1=new Text("Genre:");
        Text text2=new Text("Name:");
        Text text3= new Text("Registered:");

        TextField textField1=new TextField();
        TextField textField2=new TextField();
        TextField textField3=new TextField();

        ComboBox<String> genreCombo=new ComboBox<>();
        genreCombo.getItems().addAll("Action","Comedy","Drama","Sci-Fi");



        Button button1=new Button("Save");
        Button button2=new Button("Remove");


        GridPane gridPane=new GridPane();
        gridPane.setMinSize(600,400);
        gridPane.setPadding(new Insets(10,10,10,10));
        gridPane.setVgap(15);
        gridPane.setHgap(10);
        gridPane.setAlignment(Pos.CENTER);

        gridPane.add(text1,0,0);
        gridPane.add(genreCombo,1,0);

        gridPane.add(text2,0,1);
        gridPane.add(textField2,1,1);
        gridPane.add(button1,2,1);

        gridPane.add(text3,0,2);
        gridPane.add(textField3,1,2);
        gridPane.add(button2,2,2);


        button1.setStyle("-fx-background-color:darkslateblue;-fx-text-fill:white;-fx-font-size:13pt;");
        button2.setStyle("-fx-background-color:darkslateblue;-fx-text-fill:white;-fx-font-size:13pt;");

        text1.setStyle("-fx-font:normal bold 20px 'serif'");
        text2.setStyle("-fx-font:normal bold 20px 'serif'");
        text3.setStyle("-fx-font:normal bold 20px 'serif'");
        gridPane.setStyle("-fx-background-color:BEIGE");

        Scene scene=new Scene(gridPane);
        stage.setTitle("Movie Library System.");
        stage.setScene(scene);
        stage.show();
        button1.setOnAction(e -> {
            // 1. Get the data from the UI
            String selectedGenre = genreCombo.getValue();
            String movieName = textField2.getText();
        if (selectedGenre==null || movieName.isEmpty()){
            textField3.setText("Enter all Fields!");
            return;
        }

        movieMap.putIfAbsent(selectedGenre,new ArrayList<>());
        movieMap.get(selectedGenre).add(movieName);

        List<String>movies=movieMap.get(selectedGenre);
        textField3.setText(String.join(",",movies));
        });



    ;}

    public static void main(String[] args){
        launch();
    }
}
