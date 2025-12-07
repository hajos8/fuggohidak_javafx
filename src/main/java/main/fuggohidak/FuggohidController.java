package main.fuggohidak;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class FuggohidController implements Initializable {
    ArrayList<Fuggohid> hidak = new ArrayList<>();

    public TextField hidakSzama_TextField, hely_Textfield, orszag_Textfield, hossz_Textfield, ev_Textfield;
    public ListView<String> listview;

    public void handleExit(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void handleSearch(ActionEvent actionEvent) {
    }

    public void handleTextFields(MouseEvent mouseEvent) {
        String chosen = listview.getSelectionModel().getSelectedItem();

        for(Fuggohid hid : hidak){
            if(hid.getHid().equals(chosen)){
                hely_Textfield.setText(hid.getHely());
                orszag_Textfield.setText(hid.getOrszag());
                hossz_Textfield.setText(String.valueOf(hid.getHossz()));
                ev_Textfield.setText(String.valueOf(hid.getEv()));

                break;
            }
        }
    }

    public void handleRadioButtons(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println(System.getProperty("user.dir") + "\\fuggohidak.csv");
        hidak = CSVParser.parseCSV(System.getProperty("user.dir") + "\\fuggohidak.csv");
        System.out.println(hidak.size());

        ObservableList<String> listviewData = FXCollections.observableArrayList();

        for (Fuggohid fuggohid : hidak) {
            listviewData.add(fuggohid.getHid());
        }

        listview.setItems(listviewData);
    }
}
