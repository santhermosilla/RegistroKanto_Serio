module cl.duocuc.registrokanto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duocuc.registrokanto to javafx.fxml;
    exports cl.duocuc.registrokanto;
}