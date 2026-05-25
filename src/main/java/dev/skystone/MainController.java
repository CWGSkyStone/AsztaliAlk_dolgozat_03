package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MainController {

    @FXML
    void onClickAboutButton(ActionEvent event) {
        App.setRoot("aboutScene");
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    void onClickListButton(ActionEvent event) {
        App.setRoot("tableScene");
    }

}
