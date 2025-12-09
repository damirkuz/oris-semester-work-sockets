module ru.kuzdikenov.game {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.desktop;

    opens ru.kuzdikenov.game to javafx.fxml;
    exports ru.kuzdikenov.game;
}