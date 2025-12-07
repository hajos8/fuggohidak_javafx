package main.fuggohidak;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class FuggohidController implements Initializable {

    public ListView<String> listview;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println(System.getProperty("user.dir") + "\\fuggohidak.csv");
        ArrayList<Fuggohid> hidak = CSVParser.parseCSV(System.getProperty("user.dir") + "\\fuggohidak.csv");
        System.out.println(hidak.size());

        ObservableList<String> listviewData = FXCollections.observableArrayList();

        for (Fuggohid fuggohid : hidak) {
            listviewData.add(fuggohid.getHid());
        }

        listview.setItems(listviewData);
    }

    public void handleExit(ActionEvent actionEvent) {
    }

    public void handleSearch(ActionEvent actionEvent) {
    }

    public void handleTextFields(MouseEvent mouseEvent) {
    }

    public void handleRadioButtons(ActionEvent actionEvent) {
    }
}
