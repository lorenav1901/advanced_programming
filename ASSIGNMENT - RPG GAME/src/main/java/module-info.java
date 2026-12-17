module rpg.assignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens rpg.assignment to javafx.fxml;
    exports rpg.assignment;
}