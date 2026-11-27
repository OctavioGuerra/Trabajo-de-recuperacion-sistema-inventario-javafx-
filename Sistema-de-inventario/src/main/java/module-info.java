module com.example.sistemadeinventario {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemadeinventario to javafx.fxml;
    exports com.example.sistemadeinventario;
}