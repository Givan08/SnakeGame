module com.example.javafxsnakegame {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;
    requires java.sql;


    opens com.example.javafxsnakegame to javafx.fxml;
    exports com.example.javafxsnakegame;
}