module ru.kuzdikenov.client {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.desktop;

    requires ru.kuzdikenov.common;

    opens ru.kuzdikenov.pixelgame.client to javafx.fxml;
    exports ru.kuzdikenov.pixelgame.client;
}