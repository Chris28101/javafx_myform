module com.example.myformjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.myformjavafx to javafx.fxml;
    exports com.example.myformjavafx;
}