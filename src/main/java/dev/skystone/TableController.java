/*
* File: TableController.java
* Author: Szabó József
* Copyright: 2026, Szabó József
* Group: Szoft-I/N
* Date: 2026-05-25
* Github: https://github.com/CWGSkyStone/
* Licenc: MIT
*/

package dev.skystone;

import java.time.LocalDate;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableController {

    @FXML
    private TableColumn<Crop, Integer> IDCol;

    @FXML
    private TableView<Crop> cropTable;

    @FXML
    private TableColumn<Crop, String> nameCol;

    @FXML
    private TableColumn<Crop, Integer> quantityCol;

    @FXML
    private TableColumn<Crop, String> vineYardCol;

    @FXML
    private TableColumn<Crop, LocalDate> yearCol;

    @FXML
    void initialize(){
        List<Crop> CropList = FileHandler.readContent();
        IDCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        vineYardCol.setCellValueFactory(new PropertyValueFactory<>("vineyard"));
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        cropTable.getItems().addAll(CropList);
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
