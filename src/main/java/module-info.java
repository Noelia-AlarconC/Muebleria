module com.example.muebleria {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.example.muebleria.model to javafx.base, javafx.fxml;
    opens com.example.muebleria to javafx.fxml;
    opens com.example.muebleria.controller to javafx.fxml;
    exports com.example.muebleria;
    exports com.example.muebleria.app;
    opens com.example.muebleria.app to javafx.fxml;

}