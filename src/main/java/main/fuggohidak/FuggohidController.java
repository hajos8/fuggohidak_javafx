package main.fuggohidak;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class FuggohidController implements Initializable {
    public RadioButton elotti_RadioButton, utani_RadioButton;
    public ToggleGroup hidakSzama;
    ArrayList<Fuggohid> hidak = new ArrayList<>();

    public TextField hidakSzama_TextField, hely_Textfield, orszag_Textfield, hossz_Textfield, ev_Textfield;
    public ListView<String> listview;

    public ComboBox comboBox;
    public ListView<String> searchListview;
    public CheckBox checkbox;


    public void handleSearch() {
        String choice = (String) comboBox.getSelectionModel().getSelectedItem();
        ObservableList<String> data = FXCollections.observableArrayList();

        if (choice != null) {
            if (checkbox.isSelected()) {
                for (Fuggohid fuggohid : hidak) {

                    if (fuggohid.getOrszag().equals(choice) && fuggohid.getHossz() > 1000) {
                        data.add(fuggohid.getHid());
                    }
                }
            } else {
                for (Fuggohid fuggohid : hidak) {

                    if (fuggohid.getOrszag().equals(choice)) {
                        data.add(fuggohid.getHid());
                    }
                }
            }
        }

        System.out.println(data);

        searchListview.setItems(data);
    }

    public void handleExit(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void setComboOptions(ObservableList<String> options) {
        comboBox.setItems(options);
    }

    public void handleOpenSearch(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(FuggohidApplication.class.getResource("Kereses.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage searchStage = new Stage();
        searchStage.initModality(Modality.APPLICATION_MODAL);
        searchStage.setTitle("Keresés!");
        searchStage.setScene(scene);
        searchStage.show();

        ObservableList<String> options = FXCollections.observableArrayList();
        for (Fuggohid fuggohid : hidak) {
            if (!options.contains(fuggohid.getOrszag())) options.add(fuggohid.getOrszag());
        }

        searchStage.show();

        FuggohidController searchCtrl = fxmlLoader.getController();
        searchCtrl.setComboOptions(options);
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
        if(elotti_RadioButton.isSelected()){
            ObservableList<String> listviewData = FXCollections.observableArrayList();

            for (Fuggohid fuggohid : hidak) {
                if(fuggohid.getEv() < 2000){
                    listviewData.add(fuggohid.getHid());
                }
            }

            hidakSzama_TextField.setText(String.valueOf(listviewData.size()));
            listview.setItems(listviewData);
        }
        else{
            ObservableList<String> listviewData = FXCollections.observableArrayList();

            for (Fuggohid fuggohid : hidak) {
                if(fuggohid.getEv() >= 2000){
                    listviewData.add(fuggohid.getHid());
                }
            }

            hidakSzama_TextField.setText(String.valueOf(listviewData.size()));
            listview.setItems(listviewData);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        List<Window> open = Stage.getWindows().stream().filter(Window::isShowing).toList();

        if(!open.isEmpty()){
            return;
        }


        System.out.println(System.getProperty("user.dir") + "\\fuggohidak.csv");
        hidak = CSVParser.parseCSV(System.getProperty("user.dir") + "\\fuggohidak.csv");
        System.out.println(hidak.size());

        ObservableList<String> listviewData = FXCollections.observableArrayList();

        for (Fuggohid fuggohid : hidak) {
            listviewData.add(fuggohid.getHid());
        }

        hidakSzama_TextField.setText(String.valueOf(listviewData.size()));
        listview.setItems(listviewData);
    }
}
