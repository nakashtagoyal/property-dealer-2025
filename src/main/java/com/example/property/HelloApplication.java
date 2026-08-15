package com.example.property;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application
{
    @Override
    public void start(Stage stage) throws Exception
    {
        // Make sure this path starts with '/' to load from the classpath root
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/customerregg/customerregview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/listpropertyy/listpropertyview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/buyerinterestt/buyerinterestview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/dealsmaturedd/dealsmaturedview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/dealfinall/dealfinalview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/customertablee/customertableview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/amountstatustablee/amountstatustableview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/propertylisttablee/propertylisttableview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/chartss/chartsview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/pricechartt/pricechartview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/areachartt/areachartview.fxml"));
     // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/searchh/searchview.fxml"));
    //  FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/dashboardd/dashboardview.fxml"));
      FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/property/loginn/loginview.fxml"));

        // Load the UI
        Parent root = fxmlLoader.load();

        // Set up scene and stage
        Scene scene = new Scene(root, 639,400); // Adjusted window size
        stage.setTitle("Customer Registration");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
