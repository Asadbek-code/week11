package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) {

        HBox topBox = new HBox();
        topBox.setPadding(new Insets(12));
        Label name = new Label("Asadbek");
        name.setTextFill(Color.WHITE);
        name.setFont(Font.font("Arial",FontWeight.BOLD, 14));
        name.setStyle("-fx-background-color: #2C3E50");

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20));

        gridPane.add(new Label("Department:"),0,0);
        gridPane.add(new Label("Computer Science"),1,0);

        gridPane.add(new Label("Year:"),0,1);
        gridPane.add(new Label("1"),1,1);

        gridPane.add(new Label("GPA:"),0,2);
        gridPane.add(new Label("3.85"),1,2);


        Label bottom = new Label("New Uzbekistan University");
        bottom.setPadding(new Insets(8));
        bottom.setAlignment(Pos.CENTER);
        bottom.setStyle("-fx-background-color: #ECF0F1;" +
                "-fx-font-size: 13");

        BorderPane borderPane = new BorderPane();
        borderPane.setTop(topBox);
        borderPane.setCenter(gridPane);
        borderPane.setBottom(bottom);

        Scene scene = new Scene(borderPane,400,250);

        stage.setTitle("Profile Card");
        stage.setScene(scene);
        stage.show();

    }
    public static void main(String[] args) {
        launch();
    }
}
