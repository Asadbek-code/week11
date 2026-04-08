package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {
    @Override
    public void start(Stage stage) {
        double r = 0.5;
        double g = 0.8;
        double b = 0.1;

        Rectangle rectangle = new Rectangle(200, 200);
        rectangle.setFill(new Color(r, g, b, 1));

        Label label1 = new Label("R: "+r);
        Label label2 = new Label("G: "+g);
        Label label3 = new Label("B: "+b);

        Text text = new Text("##80CC1A");
        text.setFont(Font.font("Arial", FontWeight.BOLD,14));

        VBox vbox = new VBox();
        vbox.setSpacing(8);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);

        vbox.getChildren().addAll(rectangle,label1, label2, label3, text);

        Scene scene = new Scene(vbox, 300, 400);

        stage.setTitle("Color Mixer");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
