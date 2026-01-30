package com.yashgamerx.calculator.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CalculatorController {

    @FXML
    private Label label;

    @FXML
    private void handleZeroClick() {
        appendLabel("0");
    }
    @FXML
    private void handleOneClick() {
        appendLabel("1");
    }
    @FXML
    private void handleTwoClick() {
        appendLabel("2");
    }
    @FXML
    private void handleThreeClick() {
        appendLabel("3");
    }
    @FXML
    private void handleFourClick() {
        appendLabel("4");
    }
    @FXML
    private void handleFiveClick() {
        appendLabel("5");
    }
    @FXML
    private void handleSixClick() {
        appendLabel("6");
    }
    @FXML
    private void handleSevenClick() {
        appendLabel("7");
    }
    @FXML
    private void handleEightClick() {
        appendLabel("8");
    }
    @FXML
    private void handleNineClick() {
        appendLabel("9");
    }

    @FXML
    private void eraseOneCharacter() {
        final var text = label.getText();
        final var length = text.length()-1;
        final var lastCharacter = text.charAt(length);
        if(lastCharacter == ' '){
            label.setText(text.substring(0, length - 2));
        } else {
            if(length > 0){
                label.setText(text.substring(0, length));
            } else {
                label.setText("0");
            }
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
        final var reversedString = new StringBuilder(label.getText()).reverse().toString();
        final boolean containsDecimal = reversedString.chars()
                .takeWhile(c -> c != ' ')
                .anyMatch(c -> c == '.');
        if(!containsDecimal){
            appendLabel(".");
        }
    }

    @FXML
    private void handleAddClick() {
        appendLabel(" + ");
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
    private void handleDivision() {
        //TODO
    }

    private void appendLabel(String text){
        label.setText(label.getText()+text);
    }
}
