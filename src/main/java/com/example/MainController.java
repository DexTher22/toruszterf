package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField volumeTextfield;

    @FXML
    private TextField centralDistTextfield;

    @FXML
    private TextField radiusTextfield;
    
    @FXML
    void onClickCalcButton(ActionEvent event) {
        startCalc();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    void startCalc() {
        String radiusStr = radiusTextfield.getText();
        double radius = Double.parseDouble(radiusStr);
        String centralDistanceStr = centralDistTextfield.getText();
        double centralDistance = Double.parseDouble(centralDistanceStr);
        volumeTextfield.setText(String.valueOf(CalcArea.Calculate(radius, centralDistance)));
    }

}
