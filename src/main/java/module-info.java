module org.example.burda {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.burda to javafx.fxml;
    exports org.example.burda;
}