module com.example.project4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires junit;

    opens com.example.project4 to javafx.fxml;
    exports com.example.project4;

}
