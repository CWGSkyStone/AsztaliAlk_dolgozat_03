/*
* File: AboutController.java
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

public class AboutController {

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
