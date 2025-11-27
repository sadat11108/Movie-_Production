module com.example.movieproduction {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.movieproduction to javafx.fxml;
    exports com.example.movieproduction;
}