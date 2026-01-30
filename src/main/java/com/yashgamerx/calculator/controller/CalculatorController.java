package com.yashgamerx.calculator.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CalculatorController {

    @FXML
    private Label label;

    @FXML
    private void handleZeroClick() {
        label.setText(label.getText()+0);
    }
    @FXML
    private void handleOneClick() {
        label.setText(label.getText()+1);
    }
    @FXML
    private void handleTwoClick() {
        label.setText(label.getText()+2);
    }
    @FXML
    private void handleThreeClick() {
        label.setText(label.getText()+3);
    }
    @FXML
    private void handleFourClick() {
        label.setText(label.getText()+4);
    }
    @FXML
    private void handleFiveClick() {
        label.setText(label.getText()+5);
    }
    @FXML
    private void handleSixClick() {
        label.setText(label.getText()+6);
    }
    @FXML
    private void handleSevenClick() {
        label.setText(label.getText()+7);
    }
    @FXML
    private void handleEightClick() {
        label.setText(label.getText()+8);
    }
    @FXML
    private void handleNineClick() {
        label.setText(label.getText()+9);
    }

    @FXML
    private void eraseOneCharacter() {
        var length = label.getText().length()-1;
        if(length > 0){
            label.setText(label.getText().substring(0, length));
        } else if(length == 0){
            label.setText("0");
        }
    }

    @FXML
    private void clearAll() {
        label.setText("0");
    }

    @FXML
    private void handleEqualsClick() {
        //TODO
    }

    @FXML
    private void handleDecimalClick() {
        //TODO
    }

    @FXML
    private void handleNegateClick() {
        //TODO
    }

    @FXML
    private void handleSubtractClick() {
        //TODO
    }

    @FXML
    private void handleMultiply() {
        //TODO
    }

    @FXML
    private void handleDivideClick() {
        //TODO
    }
}
