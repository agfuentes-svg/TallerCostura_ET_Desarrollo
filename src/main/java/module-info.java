module org.agustinfuentes.tallercosturajovanna_et {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens org.agustinfuentes.tallercosturajovanna_et.controller to javafx.fxml;
    exports org.agustinfuentes.tallercosturajovanna_et;
}