module org.example.centroeventoslosaromos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.desktop;

    opens org.example.centroeventoslosaromos to javafx.fxml;
    exports org.example.centroeventoslosaromos;
    exports org.example.centroeventoslosaromos.model;
    opens org.example.centroeventoslosaromos.model to javafx.fxml;
    exports org.example.centroeventoslosaromos.controller;
    opens org.example.centroeventoslosaromos.controller to javafx.fxml;
}