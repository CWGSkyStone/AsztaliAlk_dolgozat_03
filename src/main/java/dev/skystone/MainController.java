/*
* File: MainController.java
* Author: Szabó József
* Copyright: 2026, Szabó József
* Group: Szoft-I/N
* Date: 2026-05-25
* Github: https://github.com/CWGSkyStone/
* Licenc: MIT
*/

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
