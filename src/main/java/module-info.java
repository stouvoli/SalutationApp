module ci.pigier {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens ci.pigier to javafx.graphics, javafx.fxml;
    exports ci.pigier;
}