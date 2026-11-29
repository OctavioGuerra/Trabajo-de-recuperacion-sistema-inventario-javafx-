module com.example.sistemadeinventario {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.sistemadeinventario to javafx.fxml;
    exports com.example.sistemadeinventario;
    opens com.example.sistemadeinventario.controller to javafx.fxml;
    opens com.example.sistemadeinventario.model to javafx.base;
}