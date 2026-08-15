package com.example.property.dashboard;
import java.net.URL;
import java.util.ResourceBundle;
import com.example.property.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javax.swing.text.html.ImageView;

public class dashboardcontroller
{
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    void customerregistration(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("customerregg/customerregview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void listproperty(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("listpropertyy/listpropertyview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void buyersinterest(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("buyerinterestt/buyerinterestview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


    @FXML
    void dealsmatured(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dealsmaturedd/dealsmaturedview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void areaanalysis(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("areachartt/areachartview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void bsanalysis(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("chartss/chartsview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


    @FXML
    void customerrecords(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("customertablee/customertableview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void dealfinal(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dealfinall/dealfinalview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void paymentrecords(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("amountstatustablee/amountstatustableview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void priceanalysis(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("pricechartt/pricechartview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void propertyrecords(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("propertylisttablee/propertylisttableview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void search(ActionEvent event)
    {
        try{
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("searchh/searchview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            //Scene scene1=(Scene)btnComboApp.getScene();
            //scene1.getWindow().hide();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize()
    {

    }

}
