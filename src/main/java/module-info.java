module main.fuggohidak {
    requires javafx.controls;
    requires javafx.fxml;


    opens main.fuggohidak to javafx.fxml;
    exports main.fuggohidak;
}