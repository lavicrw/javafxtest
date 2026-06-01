module SistemaDeLogin {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens br.edu.ufersa.javafxteste.jv to javafx.fxml;
    exports br.edu.ufersa.javafxteste.jv;
}