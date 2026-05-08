module lk.ijse.drivingschool {

    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;

    // Core app package
    opens lk.ijse.drivingschool to javafx.fxml;

    // Controller package — needed by FXMLLoader
    opens lk.ijse.drivingschool.controller to javafx.fxml;

    // Entity package — needed by Hibernate
    opens lk.ijse.drivingschool.entity to org.hibernate.orm.core;

    // BO packages — needed for reflection/instantiation
    opens lk.ijse.drivingschool.bo to javafx.fxml;
    opens lk.ijse.drivingschool.bo.custom to javafx.fxml;
    opens lk.ijse.drivingschool.bo.custom.impl to javafx.fxml;

    // TM and DTO — needed by PropertyValueFactory (uses reflection)
    opens lk.ijse.drivingschool.tm to javafx.base;
    opens lk.ijse.drivingschool.dto to javafx.base;

    exports lk.ijse.drivingschool;
}