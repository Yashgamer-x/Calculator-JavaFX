module com.yashgamerx.calculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.yashgamerx.calculator to javafx.fxml;
    exports com.yashgamerx.calculator;
    exports com.yashgamerx.calculator.controller;
    opens com.yashgamerx.calculator.controller to javafx.fxml;
}