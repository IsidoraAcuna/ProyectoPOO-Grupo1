module org.example.centroeventoslosaromos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens org.example.centroeventoslosaromos to javafx.fxml;
    exports org.example.centroeventoslosaromos;
}