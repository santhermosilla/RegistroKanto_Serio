module cl.duocuc.registrokanto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.desktop;


    opens cl.duocuc.registrokanto to javafx.fxml;
    exports cl.duocuc.registrokanto;
}