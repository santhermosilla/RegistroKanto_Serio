module cl.duocuc.registrokanto {
    requires javafx.controls;
    requires javafx.fxml;
    requires mysql.connector.j;
    requires java.sql;
    requires java.desktop;
    requires jdk.compiler;

    opens cl.duocuc.registrokanto.controller to javafx.fxml;
    opens cl.duocuc.registrokanto.app to javafx.fxml;
    opens cl.duocuc.registrokanto.model to javafx.base;

    exports cl.duocuc.registrokanto.app;
}