module com.yashgamerx.calculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.yashgamerx.calculator to javafx.fxml;
    exports com.yashgamerx.calculator;
}