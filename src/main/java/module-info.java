module org.example.examen2bredes {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.example.examen2bredes to javafx.fxml;
    exports org.example.examen2bredes;
}