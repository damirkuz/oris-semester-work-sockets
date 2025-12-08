package ru.kuzdikenov.game.view;

import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class MenuView extends BaseView {

    private Parent root;


    private int i = 0;

    public Parent createView() {
        Label text = new Label("Привет");
        Button button = new Button("Не гол");
        Group group = new Group(button);
        root = new FlowPane(text, button);

        button.setOnAction(event -> {

            if (i++ % 2 == 0) {
                button.setText("ГОООЛ");
            } else {
                button.setText("НЕ ГОООЛ");
            }

        });
        return root;
    }
}

