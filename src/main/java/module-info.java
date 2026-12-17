module com.example.muebleria {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.example.muebleria to javafx.fxml;
    exports com.example.muebleria;
}