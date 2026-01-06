module com.mycompany.practica_fx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.practica_fx to javafx.fxml;
    exports com.mycompany.practica_fx;
}
