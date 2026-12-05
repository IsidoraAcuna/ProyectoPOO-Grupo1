module org.example.poyectopoogrupo1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.poyectopoogrupo1 to javafx.fxml;
    exports org.example.poyectopoogrupo1;
}