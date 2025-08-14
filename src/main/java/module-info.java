module com.isa.employeeapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.isa.employeeapp to javafx.fxml;
    exports com.isa.employeeapp;
    exports com.isa.employeeapp.model;
    opens com.isa.employeeapp.model to javafx.fxml;
    exports com.isa.employeeapp.dao;
    opens com.isa.employeeapp.dao to javafx.fxml;
    exports com.isa.employeeapp.controller;
    opens com.isa.employeeapp.controller to javafx.fxml;
    exports com.isa.employeeapp.config;
    opens com.isa.employeeapp.config to javafx.fxml;
}
