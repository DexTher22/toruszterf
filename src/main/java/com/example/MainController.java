/*
* File: MainController.java
* Author: Magyar Márk 
* Copyright: 2026, Magyar Márk
* Group: Szoft I/N
* Date: 2026-04-17
* Github: https://github.com/DexTher22/toruszterf
* Licenc: MIT
*/


package com.example;

import java.util.InputMismatchException;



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
        if(!isNumber(radiusStr)){
            throw new InputMismatchException();
        }
        double radius = Double.parseDouble(radiusStr);
        String centralDistanceStr = centralDistTextfield.getText();
        if(!isNumber(centralDistanceStr)){
            throw new InputMismatchException();
        }
        double centralDistance = Double.parseDouble(centralDistanceStr);
        double volume = Torus.calcVolume(radius, centralDistance);
        volumeTextfield.setText(String.valueOf(volume));
    }

    boolean isNumber(String input) {

        return input.matches("^[0-9]+$");
        
    }

}
