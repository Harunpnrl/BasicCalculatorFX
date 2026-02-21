package com.pnrl.basiccalculatorfx;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.math.BigInteger;

public class CalculatorController {

    private boolean operatorJustPressed = false;
    private boolean startNewNumber = true;
    private boolean isDarkTheme = true;

    private Button[] numberButtons;
    private Button[] operatorButtons;

    private double firstOperand = 0;
    private String operator = "";

    @FXML private TextField textField;
    @FXML private Pane pane;

    @FXML private Button
            bt0, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, btDot, btRound, btClear,
            btSummation, btSubtract, btDivision, btMultiply, btRemainder, btEquals,
            btPower, btSquare, btSqrt, btAbsolute, btSign, btFactorial, btInverse,
            btEuler, btPi, btTheme;

    @FXML
    public void initialize() {

        numberButtons = new Button[]{
                bt0, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, btDot, btRound, btClear, btTheme
        };

        operatorButtons = new Button[]{
                btSummation, btSubtract, btDivision, btMultiply, btRemainder, // OPERATORS
                btPower, btSquare, btSqrt, btAbsolute, btSign, btFactorial, btInverse, btEuler, btPi // UNARY OPERATORS
        };
    }

    /* ===================== NUMBER BUTTONS ===================== */

    @FXML
    private void handleNumberButtons(ActionEvent event) {
        Button clicked = (Button) event.getSource();
        String value = clicked.getText();

        if (operatorJustPressed || startNewNumber) {
            textField.setText(value);
            operatorJustPressed = false;
            startNewNumber = false;
        } else {
            textField.setText(textField.getText() + value);
        }
    }

    /* ===================== OPERATOR BUTTONS ===================== */

    @FXML
    private void handleOperatorButtons(ActionEvent event) {

        if (!textField.getText().matches("-?\\d+(\\.\\d+)?")) {
            error();
            return;
        }

        if (!operator.isEmpty()) {
            computeIfPossible();
        } else {
            firstOperand = Double.parseDouble(textField.getText());
        }

        Button clicked = (Button) event.getSource();
        String op = clicked.getText();
        operator = op.equals("xʸ") ? "^" : op;

        operatorJustPressed = true;
    }

    /* ===================== EQUALS ===================== */

    @FXML
    private void handleBtEquals() {
        if (!computeIfPossible()) {
            error();
            return;
        }
        resetState();
    }

    /* ===================== UNARY OPERATIONS ===================== */

    @FXML
    private void handleBtAbsolute() {
        Double v = getValidSingleNumber();
        if (v == null) error();
        else apply(Math.abs(v));
    }

    @FXML
    private void handleBtSquare() {
        Double v = getValidSingleNumber();
        if (v == null) error();
        else apply(v * v);
    }

    @FXML
    private void handleBtSqrt() {
        Double v = getValidSingleNumber();
        if (v == null || v < 0) error();
        else apply(Math.sqrt(v));
    }

    @FXML
    private void handleBtInverse() {
        Double v = getValidSingleNumber();
        if (v == null || v == 0) error();
        else apply(1 / v);
    }

    @FXML
    private void handleBtSign() {
        Double v = getValidSingleNumber();
        if (v == null) error();
        else apply(-v);
    }

    /* ===================== FACTORIAL ===================== */

    @FXML
    private void handleBtFactorial() {
        String text = textField.getText();

        if (!text.matches("\\d+")) {
            error();
            return;
        }

        int n = Integer.parseInt(text);
        if (n > 1000) {
            textField.setText("Too large");
            return;
        }

        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }

        textField.setText(result.toString());
        resetState();
    }

    /* ===================== CONSTANTS & ROUND ===================== */

    @FXML
    private void handleBtEuler() {
        textField.setText(format(Math.E));
        resetState();
    }

    @FXML
    private void handleBtPi() {
        textField.setText(format(Math.PI));
        resetState();
    }

    @FXML
    private void handleBtRound() {
        Double v = getValidSingleNumber();
        if (v == null) error();
        else apply(Math.round(v));
    }

    /* ===================== CLEAR ===================== */

    @FXML
    private void handleBtClear() {
        textField.setText("0");
        resetState();
    }

    /* ===================== THEME ===================== */

    @FXML
    private void handleBtTheme() {
        if (isDarkTheme) applyLightTheme();
        else applyDarkTheme();

        isDarkTheme = !isDarkTheme;
    }

    /* ===================== HELPERS ===================== */

    private boolean computeIfPossible() {
        if (operator.isEmpty()) return false;

        Double v = getValidSingleNumber();
        if (v == null) return false;

        double secondOperand = v;
        double result;

        switch (operator) {
            case "+" -> result = firstOperand + secondOperand;
            case "-" -> result = firstOperand - secondOperand;
            case "*" -> result = firstOperand * secondOperand;
            case "/" -> {
                if (secondOperand == 0) {
                    error();
                    return false;
                }
                result = firstOperand / secondOperand;
            }
            case "%" -> result = firstOperand % secondOperand;
            case "^" -> result = Math.pow(firstOperand, secondOperand);
            default -> { return false; }
        }

        firstOperand = result;
        textField.setText(format(result));
        return true;
    }

    private void apply(double value) {
        textField.setText(format(value));
        resetState();
    }

    private void error() {
        textField.setText("Error");
        resetState();
    }

    private void resetState() {
        firstOperand = 0;
        operator = "";
        operatorJustPressed = false;
        startNewNumber = true;
    }

    private Double getValidSingleNumber() {
        String text = textField.getText();
        if (text == null || !text.matches("-?\\d+(\\.\\d+)?")) {
            return null;
        }
        return Double.parseDouble(text);
    }

    private String format(double value) {
        return (value == (long) value)
                ? String.valueOf((long) value)
                : String.valueOf(value);
    }

    /* ===================== THEMES ===================== */

    private void applyLightTheme() {
        pane.setStyle("-fx-background-color: #C599B6;");
        textField.setStyle("-fx-background-color: #E6B2BA; -fx-text-fill: white;");
        btEquals.setStyle("-fx-background-color: #FAD0C4; -fx-text-fill: white;");
        for (Button b : numberButtons) {
            b.setStyle(
                    " -fx-background-color: #E6B2BA;" +
                    " -fx-text-fill: white; "); }
        for (Button b : operatorButtons) {
            b.setStyle(
                    " -fx-background-color: #E6B2BA;" +
                            " -fx-text-fill: white; "); }
    }

    private void applyDarkTheme() {
        pane.setStyle("-fx-background-color: #1f1f1f;");
        textField.setStyle("-fx-background-color: #444444; -fx-text-fill: white;");
        btEquals.setStyle("-fx-background-color: #a97af5; -fx-text-fill: white;");
        for (Button b : numberButtons) {
            b.setStyle(
                    " -fx-background-color: #444444;" +
                            " -fx-text-fill: white; "); }
        for (Button b : operatorButtons) {
            b.setStyle(
                    " -fx-background-color: #595959;" +
                            " -fx-text-fill: white; "); }
    }
}
