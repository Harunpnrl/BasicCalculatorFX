package com.pnrl.basiccalculatorfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculatorFX extends Application {
    @Override
    public void start(Stage calculatorStage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CalculatorFX.class.getResource("calculator-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        calculatorStage.setTitle("CalculatorFX by Harunpnrl");
        calculatorStage.setScene(scene);
        calculatorStage.setResizable(false);
        calculatorStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}