module com.example.d_fuchs_test1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.d_fuchs_test1 to javafx.fxml;
    exports com.example.d_fuchs_test1;
}