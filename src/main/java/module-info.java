module sys.main {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens sys.main to javafx.fxml;
    exports sys.main;
}