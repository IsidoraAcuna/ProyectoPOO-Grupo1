module org.example.centroeventoslosaromos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.desktop;

    opens org.example.centroeventoslosaromos.model to javafx.base;
    opens org.example.centroeventoslosaromos to javafx.fxml;
    opens org.example.centroeventoslosaromos.controller to javafx.fxml;

    exports org.example.centroeventoslosaromos;
    exports org.example.centroeventoslosaromos.model;
    exports org.example.centroeventoslosaromos.controller;
}