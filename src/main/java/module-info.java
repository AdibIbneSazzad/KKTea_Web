module com.example.kktea_web {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.example.kktea_web;


    opens com.example.kktea_web to javafx.fxml;
    exports com.example.kktea_web;
}