package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) {
        VBox vbox = new VBox();
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);

        Circle circle1 = new Circle(30);
        circle1.setFill(Color.RED);
        circle1.setStroke(Color.DARKGRAY);
        circle1.setStrokeWidth(2);
        circle1.setOpacity(1.0);

        Text stop = new Text("Stop");
        stop.setFont(Font.font("Times New Roman", FontWeight.BOLD,18));

        Circle circle2 = new Circle(30);
        circle2.setFill(Color.YELLOW);
        circle2.setStroke(Color.DARKGRAY);
        circle2.setStrokeWidth(2);
        circle2.setOpacity(0.3);

        Circle circle3 = new Circle(30);
        circle3.setFill(Color.GREEN);
        circle3.setStroke(Color.DARKGRAY);
        circle3.setStrokeWidth(2);
        circle3.setOpacity(0.3);

        vbox.getChildren().addAll(circle1, stop,circle2,circle3);

        Scene scene = new Scene(vbox, 300, 300);
        scene.setFill(Color.DARKGRAY);

        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }

}
