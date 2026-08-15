package com.example.property.login;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;
import com.example.property.HelloApplication;

public class logincontroller
{
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private javafx.scene.control.PasswordField PasswordField;

    @FXML
    private TextField TxttFieldUsername;
    @FXML
    private Label lblstatus;

    @FXML
    void handleLogin(ActionEvent event)
    {
        String username = TxttFieldUsername.getText();
        String password = PasswordField.getText();

        if (username.equals("Nakashta Goyal") && password.equals("3030"))
        {
            try
            {
                Parent root = FXMLLoader.load(HelloApplication.class.getResource("dashboardd/dashboardview.fxml"));
                Stage stage = new Stage();
                stage.setTitle("Dashboard");
                stage.setScene(new Scene(root));
                stage.show();
                ((Stage) TxttFieldUsername.getScene().getWindow()).close();

            }
            catch (Exception e)
            {
                e.printStackTrace();
                lblstatus.setText("Failed to load dashboard.");
            }
        }
        else
        {
            lblstatus.setText("Invalid username or password.");
        }
    }

    @FXML
    void initialize()
    {

    }
}