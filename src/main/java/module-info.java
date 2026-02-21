module com.pnrl.basiccalculatorfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.pnrl.basiccalculatorfx to javafx.fxml;
    exports com.pnrl.basiccalculatorfx;
}