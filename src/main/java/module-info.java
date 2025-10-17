module co.edu.uniquindio.parcialunidadii {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.parcialunidadii to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii;
    exports co.edu.uniquindio.parcialunidadii.Singleton;
    opens co.edu.uniquindio.parcialunidadii.Singleton to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii.Factory;
    opens co.edu.uniquindio.parcialunidadii.Factory to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii.Decorator;
    opens co.edu.uniquindio.parcialunidadii.Decorator to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii.Builder;
    opens co.edu.uniquindio.parcialunidadii.Builder to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii.Facade;
    opens co.edu.uniquindio.parcialunidadii.Facade to javafx.fxml;
    exports co.edu.uniquindio.parcialunidadii.controller;
    opens co.edu.uniquindio.parcialunidadii.controller to javafx.fxml;
}