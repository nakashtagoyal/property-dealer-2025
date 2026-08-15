package com.example.property.dealsmatured;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import com.example.property.customerreg.mysqldbconnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class dealsmaturedcontroller
{
    @FXML private ResourceBundle resources;
    @FXML private URL location;
    @FXML private TextField advancetxt;
    @FXML private TextField balancetxt;
    @FXML private ComboBox<String> bmobilecombo;
    @FXML private TextField bnametxt;
    @FXML private TextField comissiontxt;
    @FXML private DatePicker dod;
    @FXML private Label lblstatus;
    @FXML private ComboBox<String> pidcombo;
    @FXML private DatePicker rd;
    @FXML private TextField smobiletxt;
    @FXML private TextField snametxt;
    @FXML private TextField totaltxt;
    @FXML private TextField corporationtxt;


    @FXML
    void dodone(ActionEvent event)
    {
        String query = "INSERT INTO dealsmatured(rid, seekerscontact, seekersname, traderscontact, tradersname, dateofregister, dateofdeal, totalamount, advancedpayment, balancedpayment, commissionengrossed, corporationno) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";


        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, Integer.parseInt(pidcombo.getValue()));
            ps.setString(2, bmobilecombo.getValue());
            ps.setString(3, bnametxt.getText());
            ps.setString(4, smobiletxt.getText());
            ps.setString(5, snametxt.getText());
            ps.setDate(6, java.sql.Date.valueOf(rd.getValue()));
            ps.setDate(7, java.sql.Date.valueOf(dod.getValue()));
            ps.setString(8, totaltxt.getText());
            ps.setString(9, advancetxt.getText());
            ps.setString(10, balancetxt.getText());
            ps.setString(11, comissiontxt.getText());
            ps.setString(12, corporationtxt.getText());

            int result = ps.executeUpdate();

            if (result > 0) {
                lblstatus.setText(" Deal recorded successfully.");
                System.out.println("Inserted into dealsmatured.");

                String updateQuery = "UPDATE propertylist SET stauts = 0 WHERE rid = ? AND stauts = 1";
                try (PreparedStatement updatePst = con.prepareStatement(updateQuery))
                {
                    updatePst.setInt(1, Integer.parseInt(pidcombo.getValue()));

                    int rowsAffected = updatePst.executeUpdate();
                    System.out.println(rowsAffected + " rows updated in propertylist.");

                    pidcombo.getItems().remove(pidcombo.getValue());
                }
            }
            else
            {
                lblstatus.setText(" Failed to record the deal.");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
            System.out.println(e.getMessage());
            lblstatus.setText(" Error occurred while recording deal.");
        }
    }

    @FXML
    void doclear(ActionEvent event)
    {
        bmobilecombo.setValue(null);
        bnametxt.setText(null);
        smobiletxt.clear();
        snametxt.clear();
        pidcombo.setValue(null);
        rd.setValue(null);
        dod.setValue(null);
        totaltxt.clear();
        advancetxt.clear();
        balancetxt.clear();
        comissiontxt.clear();
        lblstatus.setText(null); //optional
        corporationtxt.clear();
    }

    @FXML
    void getbname(ActionEvent event)
    {
        String bselcontact = bmobilecombo.getSelectionModel().getSelectedItem();

        if (bselcontact == null || bselcontact.trim().isEmpty())
        {
            lblstatus.setText("Please select a buyer contact.");
            System.out.println("No buyer contact is selected");
            return;
        }
        String query="SELECT name FROM buyerinterest WHERE contact = ?";
        try
        {
            PreparedStatement bpst = con.prepareStatement(query);
            bpst.setString(1, bselcontact);
            ResultSet brst = bpst.executeQuery();

            if (brst.next())
            {
                bnametxt.setText(brst.getString("name"));
                lblstatus.setText("Buyer name loaded successfully");
            }
            else
            {
                lblstatus.setText("No buyer found for selected contact.");
            }
        }
        catch (Exception e)
        {
            lblstatus.setText("Error fetching buyer name");
            e.printStackTrace();
        }
    }

    @FXML
    void selectrid(ActionEvent event)
    {
      //  String selectedRid = pidcombo.getSelectionModel().getSelectedItem();
          String selectedRid=pidcombo.getValue();

        if (selectedRid == null || selectedRid.trim().isEmpty())
        {
            lblstatus.setText("Please select a valid RID");
            return;
        }
        try
        {
            //check if deal is already recorded for this RID
            PreparedStatement checkStmt=con.prepareStatement("SELECT COUNT(*) FROM dealsmatured WHERE rid=?");
            checkStmt.setInt(1,Integer.parseInt(selectedRid));
            ResultSet checkResult=checkStmt.executeQuery();
            if(checkResult.next() && checkResult.getInt(1)>0)
            {
                lblstatus.setText("Deal is already done for this property.");
                return; //skip further loading
            }
            PreparedStatement pst = con.prepareStatement("SELECT name, contact, price, corporationno FROM propertylist WHERE rid = ?");
            pst.setInt(1, Integer.parseInt(selectedRid));

            ResultSet rs = pst.executeQuery();

            if (rs.next())
            {
                String name = rs.getString("name");
                String contact = rs.getString("contact");
                int price = rs.getInt("price");
                String corporationno=rs.getString("corporationno");

                float commission=price*0.06f;
                float totalWithCommission= price+commission;

                snametxt.setText(name);
                smobiletxt.setText(contact);
                totaltxt.setText(String.valueOf(totalWithCommission));
                comissiontxt.setText(String.format("%.2f",commission));
                corporationtxt.setText(corporationno);
                System.out.println("Seller and pricing info updated.");
            }
            else
            {
                System.out.println("No property record found for selected RID.");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private void payadvgetbal()
    {
        try
      {
        double totalAmount = Double.parseDouble(totaltxt.getText());
        double advancepay = Double.parseDouble(advancetxt.getText());
        double balance = totalAmount - advancepay;
        balancetxt.setText(String.format("%.2f", balance));
      }
      catch (NumberFormatException e)
      {
          balancetxt.setText("0.00"); //fallback if values are not valid
      }
    }

    Connection con;
    @FXML
    void initialize()
    {
        con= mysqldbconnection.MySQLDbconnection();
        if(con==null)
        {
            System.out.println("Connection error");
            return;
        }
        try
        {
            PreparedStatement bstmt = con.prepareStatement("select distinct contact FROM buyerinterest");
            ResultSet bres = bstmt.executeQuery();
            while (bres.next())
            {
                String bcontact = bres.getString("contact");
                bmobilecombo.getItems().add(bcontact);
            }

            PreparedStatement ridStmt = con.prepareStatement("SELECT rid FROM propertylist ORDER BY rid ASC");
            ResultSet ridRes = ridStmt.executeQuery();
            while (ridRes.next())
            {
                pidcombo.getItems().add(String.valueOf(ridRes.getInt("rid")));
            }
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
        //Reat-Time balance calculation
        advancetxt.textProperty().addListener((obs, oldVal, newVal) -> payadvgetbal());
        totaltxt.textProperty().addListener((obs, oldVal, newVal) -> payadvgetbal());

    }
}
