package com.example.property.customerreg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

public class customerregcontroller
{
    @FXML private ResourceBundle resources;
    @FXML private URL location;
    @FXML private TextField addresstxt;
    @FXML private TextField adhaarnumbertxt;
    @FXML private TextField contactnumbertxt;
    @FXML private TextField emailidtxt;
    @FXML private TextField nametxt;
    @FXML private ComboBox<String> occupationcombobox;
    @FXML TextField referredbytxt;
    @FXML private ImageView imagepreview;
    @FXML private ComboBox<String> selectcustomer;

    @FXML
    void doclear(ActionEvent event)
    {
        adhaarnumbertxt.setText(null);
        adhaarnumbertxt.setDisable(false);

        nametxt.setText(null);
        nametxt.setDisable(false);

        contactnumbertxt.setText(null);
        contactnumbertxt.setDisable(false);

        addresstxt.setText(null);
        addresstxt.setDisable(false);

        emailidtxt.setText(null);
        emailidtxt.setDisable(false);

        referredbytxt.setText(null);
        referredbytxt.setDisable(false);

        occupationcombobox.setValue(null);
        selectcustomer.setValue(null);

        imagepreview.setImage(null);

    }

    @FXML
    void dodelete(ActionEvent event)
    {
        String query = "DELETE FROM customers WHERE contact=?";
        try
        {
            String contact = contactnumbertxt.getText();
            if (contactnumbertxt== null)
            {
                System.out.println("No contact number selected for deletion.");
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, contact);

            int count = pst.executeUpdate();
            if (count > 0)
            {
                contactnumbertxt.getText().trim().isEmpty();
                System.out.println(" record deleted successfully.");
                doclear(event);
            }
            else
            {
                System.out.println("Deletion failed — no matching contact number.");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
String picpath;
    @FXML
    void dosave(ActionEvent event)
    {
       // create table customers( contact int primary key, name varchar(100), emailid varchar(100), address varchar(300), adhaarno int, occupation varchar(50), refby varchar(100), picpath varchar(100));
        String query = "INSERT INTO customers (name,contact, emailid, address, adhaarno,occupation, refby, category, picpath) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = mysqldbconnection.MySQLDbconnection();
             PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, nametxt.getText());
            ps.setString(2, contactnumbertxt.getText());
            ps.setString(3, emailidtxt.getText());
            ps.setString(4, addresstxt.getText());
            ps.setString(5, adhaarnumbertxt.getText());
            ps.setString(6, occupationcombobox.getValue());
            ps.setString(7, referredbytxt.getText());
            ps.setString(8,selectcustomer.getValue());
            ps.setString(9,picpath);

            ps.executeUpdate();
            System.out.println("Record saved.");
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            System.out.println(ex.getMessage());
        }

    }
String picp;
    @FXML
    void dosearch(ActionEvent event)
    {
        String query = "SELECT * FROM customers WHERE contact=?";

        try
        {
            String contactno = contactnumbertxt.getText();
            if (contactno == null || contactno.isEmpty())
            {
                System.out.println("No Customer ID selected");
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, contactno);  // Changed to setString because contact is VARCHAR

            ResultSet res = pst.executeQuery();

            if (res.next())
            {
                nametxt.setText(res.getString("name"));
                contactnumbertxt.setText(res.getString("contact"));
                addresstxt.setText(res.getString("address"));
                adhaarnumbertxt.setText(res.getString("adhaarno"));
                emailidtxt.setText(res.getString("emailid"));
                referredbytxt.setText(res.getString("refby"));
                occupationcombobox.setValue(res.getString("occupation"));
                selectcustomer.setValue(res.getString("category"));

                 this.picp = res.getString("picpath");
                File imgFile = new File(picp);
                if (imgFile.exists()) {
                    imagepreview.setImage(new Image(new FileInputStream(imgFile)));
                }
                else
                {
                    imagepreview.setImage(null);
                    System.out.println("Image not found: " + picp);
                }
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    void doupdate(ActionEvent event)
    {
        String query = "UPDATE customers SET name = ?, address = ?, adhaarno = ?, emailid = ?, picpath = ?, occupation = ?, refby = ?, category = ? WHERE contact = ?";

        try
        {
            if (con == null)
            {
                System.out.println("Database connection is not initialized.");
                return;
            }

            if (nametxt.getText().trim().isEmpty())
            {
                System.out.println("Please enter the customer name to update.");
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, nametxt.getText());
            pst.setString(2, addresstxt.getText());
            pst.setString(3, adhaarnumbertxt.getText());
            pst.setString(4, emailidtxt.getText());
            pst.setString(5, picpath);
            pst.setString(6, occupationcombobox.getValue());
            pst.setString(7, referredbytxt.getText());
            pst.setString(8, contactnumbertxt.getText());
            pst.setString(9, selectcustomer.getValue());

            int count = pst.executeUpdate();
            if (count == 0) {
                System.out.println("No customer found with name: " + contactnumbertxt.getText());
            }
            else
            {
                System.out.println("Customer record updated successfully.");
            }
        }
        catch (Exception exp)
        {
            System.out.println("Error updating customer: " + exp.getMessage());
            exp.printStackTrace();
        }
    }

    @FXML
    void douploadpic(ActionEvent event)
    {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().addAll(
        new FileChooser.ExtensionFilter("All Images", "*.jpg", "*.png"));

        File file = chooser.showOpenDialog(null);
        if (file != null) {
           this.picpath = file.getAbsolutePath(); // Make sure this updates correctly

            try
            {
                Image image = new Image(new FileInputStream(file));
                imagepreview.setImage(image);
                System.out.println("Image uploaded. Path: " + picpath); //  Confirm path
            }
            catch (FileNotFoundException e)
            {
                System.out.println("Error loading image: " + e.getMessage());
                imagepreview.setImage(null); // Graceful fallback
            }
        }
          else
        {
            System.out.println("No image selected.");
        }
    }
    Connection con;
    @FXML
    void initialize()
    {
         con=mysqldbconnection.MySQLDbconnection();
        if(con==null)
        {
            System.out.println("Connection error");
            return;
        }
        occupationcombobox.getItems().addAll("Students","Teacher","Doctor","Advocate","Ceo"," Manager", "Dancer", "Singer","Painter" ,"Plumber","Model","Actor", " Engineer", "CA", "Police officer");
        selectcustomer.getItems().addAll("Buyer", "Seller", "Buyer and Seller");
    }
}
