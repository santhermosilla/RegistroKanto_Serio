module cl.duocuc.registrokanto {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duocuc.registrokanto to javafx.fxml;
    exports cl.duocuc.registrokanto;
}