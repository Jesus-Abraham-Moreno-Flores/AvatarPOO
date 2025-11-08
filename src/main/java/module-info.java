module org.example.avatar {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens org.example.avatar to javafx.fxml;
    exports org.example.avatar;
    exports org.example.avatar.personajes;
    opens org.example.avatar.personajes to javafx.fxml;
}