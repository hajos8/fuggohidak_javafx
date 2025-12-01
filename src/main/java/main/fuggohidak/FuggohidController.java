package main.fuggohidak;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class FuggohidController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println(System.getProperty("user.dir") + "\\fuggohidak.csv");
        ArrayList<Fuggohid> hidak = CSVParser.parseCSV(System.getProperty("user.dir") + "\\fuggohidak.csv");
        System.out.println(hidak.size());
    }
}
