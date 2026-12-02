module project.jace {
    requires javafx.controls;
    requires javafx.fxml;

    opens project.jace to javafx.fxml;
    exports project.jace;
}
