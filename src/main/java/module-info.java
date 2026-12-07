module org.example.centroeventoslosaromos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.centroeventoslosaromos to javafx.fxml;
    exports org.example.centroeventoslosaromos;
}