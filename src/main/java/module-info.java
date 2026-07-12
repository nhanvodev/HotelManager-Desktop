module com.example.hotelmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires poi.ooxml;
    requires poi;

    opens com.example.hotelmanager to javafx.fxml;
    exports com.example.hotelmanager;
    exports com.example.hotelmanager.Controller;
    opens com.example.hotelmanager.Controller to javafx.fxml;
    exports com.example.hotelmanager.model;
    opens com.example.hotelmanager.model to javafx.base;
    exports com.example.hotelmanager.AddController;
    opens com.example.hotelmanager.AddController to javafx.fxml;
    exports com.example.hotelmanager.EditController;
    opens com.example.hotelmanager.EditController to javafx.fxml;

}