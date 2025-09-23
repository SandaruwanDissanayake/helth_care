module lk.dp.healthcare.healthcare {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.bootstrapfx.core;
    requires java.prefs;
    requires java.xml;
    requires java.sql;
    requires java.desktop;

    opens lk.dp.healthcare.healthcare.model to javafx.base;
    opens lk.dp.healthcare.healthcare to javafx.fxml;
    opens lk.dp.healthcare.healthcare.controller to javafx.fxml;
    opens lk.dp.healthcare.healthcare.controller.dialog_box to javafx.fxml;
    exports lk.dp.healthcare.healthcare;
}