package com.example.ejemplo1_s2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
       VBox root = new VBox();
       root.setSpacing(10);
       root.setPadding(new javafx.geometry.Insets(20));

        Label lblTitle = new Label("Calculadora Basica");
        Label lblNumber1 = new Label("Numero 1: ");
        TextField tfNumber1 = new TextField();
        Label lblNumber2 = new Label("Numero 2: ");
        TextField tfNumber2 = new TextField();
        Label lblResult = new Label("Resultado: 0 ");

        Button btnSum = new Button("+");
        Button btnSub = new Button("-");
        Button btnMul = new Button("*");
        Button btnDiv = new Button("/");

        btnSum.setOnAction(e -> {
            int n1 = Integer.parseInt(tfNumber1.getText());
            int n2 = Integer.parseInt(tfNumber2.getText());
            int result = HelloController.sum(n1, n2);
            lblResult.setText("Resultado: " + result);
        });
        btnSub.setOnAction(e -> {
            int n1 = Integer.parseInt(tfNumber1.getText());
            int n2 = Integer.parseInt(tfNumber2.getText());
            int result = HelloController.sub(n1, n2);
            lblResult.setText("Resultado: " + result);
        });
        btnMul.setOnAction(e -> {
            int n1 = Integer.parseInt(tfNumber1.getText());
            int n2 = Integer.parseInt(tfNumber2.getText());
            int result = HelloController.mul(n1, n2);
            lblResult.setText("Resultado: " + result);
        });
        btnDiv.setOnAction(e -> {
            float n1 = Float.parseFloat(tfNumber1.getText());
            float n2 = Float.parseFloat(tfNumber2.getText());
            float result = HelloController.div(n1, n2);
            lblResult.setText("Resultado: " + result);
        });


        HBox buttons = new HBox();
        buttons.setSpacing(10);
        buttons.setPadding(new Insets(10));
        buttons.setStyle("-fx-border-radius: 10; -fx-border-color: #ab0036");
        buttons.getChildren().addAll(btnSum, btnSub, btnMul, btnDiv);





        root.getChildren().addAll(lblTitle, lblNumber1, tfNumber1, lblNumber2, tfNumber2, lblResult, buttons);


       Scene scene = new Scene(root, 300, 280);;
       stage.setScene(scene);
       stage.setTitle("Ejemplo 1 - Sesion 2");
       stage.show();
    }
}
