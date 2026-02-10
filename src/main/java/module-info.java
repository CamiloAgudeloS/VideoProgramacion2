module com.example.videoprogramacion2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.videoprogramacion2 to javafx.fxml;
    exports com.example.videoprogramacion2;
}