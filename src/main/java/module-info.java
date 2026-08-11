module com.example.guiapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.guiapp to javafx.fxml;
    exports com.example.guiapp;
}