package com.example.property.dealfinal;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import com.example.property.customerreg.mysqldbconnection;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class dealfinalcontroller {
    @FXML private ResourceBundle resources;
    @FXML private URL location;
    @FXML private ComboBox<String> buyercontactcombo;
    @FXML private TextField buyernametxt;
    @FXML private Label lblstatus;
    @FXML private TableView<bean> pendingbalancetable;

    @FXML
    void doclear(ActionEvent event)
    {
        buyercontactcombo.setValue(null);
        buyernametxt.clear();
        pendingbalancetable.getItems().clear();
        lblstatus.setText("");
    }

    @FXML
    void getbuyername(ActionEvent event) {
        String selectedSeekerContact = buyercontactcombo.getValue();

        if (selectedSeekerContact == null || selectedSeekerContact.trim().isEmpty()) {
            lblstatus.setText("Please select a seeker contact.");
            return;
        }

        String query = "SELECT seekersname FROM dealsmatured WHERE seekerscontact = ? AND balancedpayment != '0'";
        try (PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, selectedSeekerContact);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                buyernametxt.setText(rs.getString("seekersname"));
                lblstatus.setText("Seeker name loaded successfully.");
            } else {
                lblstatus.setText("No seeker found with pending balance.");
            }
        } catch (Exception e) {
            lblstatus.setText("Error fetching seeker name.");
            e.printStackTrace();
        }
    }

    @FXML
    void dopaid(ActionEvent event)
    {
        bean selectedDeal = pendingbalancetable.getSelectionModel().getSelectedItem();

        if (selectedDeal == null) {
            lblstatus.setText("Please select a deal to pay off.");
            return;
        }

        try {
            // Update balance to 0
            String updateQuery = "UPDATE dealsmatured SET balancedpayment = '0' WHERE rid = ?";
            PreparedStatement pst = con.prepareStatement(updateQuery);
            pst.setInt(1, selectedDeal.getRid());
            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                // Remove from TableView
                pendingbalancetable.getItems().remove(selectedDeal);

                // Check if contact should be removed from ComboBox
                String seekerContact = selectedDeal.getSeekerscontact();
                PreparedStatement checkStmt = con.prepareStatement("SELECT COUNT(*) FROM dealsmatured WHERE seekerscontact = ? AND balancedpayment != '0'");
                checkStmt.setString(1, seekerContact);
                ResultSet rsCheck = checkStmt.executeQuery();

                if (rsCheck.next() && rsCheck.getInt(1) == 0) {
                    buyercontactcombo.getItems().remove(seekerContact);
                }

                // Show confirmation alert
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Payment Confirmation");
                alert.setHeaderText("Pending balance has been paid.");
                alert.setContentText("Deal finalized successfully.");
                alert.showAndWait();

                lblstatus.setText("Payment complete. Deal finalized.");
            } else {
                lblstatus.setText("Update failed. Please check the record.");
            }

        } catch (Exception ex) {
            lblstatus.setText("Error while processing payment.");
            ex.printStackTrace();
        }
    }

    @FXML
    void doshowpendingbalance(ActionEvent event) {
        String selectedContact = buyercontactcombo.getValue();
        if (selectedContact == null || selectedContact.trim().isEmpty()) {
            lblstatus.setText("Please select a seeker contact.");
            return;
        }
        ObservableList<bean> data = getPendingDeals(selectedContact);
        pendingbalancetable.setItems(data);
        lblstatus.setText("Pending deals loaded for " + selectedContact);
    }

    ObservableList<bean> getPendingDeals(String seekersContact) {
        ObservableList<bean> list = FXCollections.observableArrayList();
        try {
            String query = "SELECT * FROM dealsmatured WHERE seekerscontact = ? AND balancedpayment != '0'";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, seekersContact);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                list.add(new bean(
                        rs.getInt("rid"),
                        rs.getString("seekerscontact"),
                        rs.getString("seekersname"),
                        rs.getString("traderscontact"),
                        rs.getString("tradersname"),
                        rs.getString("dateofregister"),
                        rs.getString("dateofdeal"),
                        rs.getString("totalamount"),
                        rs.getString("advancedpayment"),
                        rs.getString("balancedpayment"),
                        rs.getString("commissionengrossed"),
                        rs.getString("corporationno")
                ));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    Connection con;
    @FXML
    void initialize() {
        con = mysqldbconnection.MySQLDbconnection();
        if (con == null) {
            System.out.println("Connection error");
            return;
        }

        try {
            PreparedStatement stmt = con.prepareStatement(
                    "SELECT DISTINCT seekerscontact FROM dealsmatured WHERE balancedpayment != '0' AND balancedpayment IS NOT NULL"
            );
            ResultSet res = stmt.executeQuery();
            while (res.next()) {
                buyercontactcombo.getItems().add(res.getString("seekerscontact"));
            }
        } catch (Exception exp) {
            exp.printStackTrace();
        }

        TableColumn<bean, Integer> ridC = new TableColumn<>("RID");
        ridC.setCellValueFactory(new PropertyValueFactory<>("rid"));

        TableColumn<bean, String> seekerC = new TableColumn<>("Seeker Contact");
        seekerC.setCellValueFactory(new PropertyValueFactory<>("seekerscontact"));

        TableColumn<bean, String> bnameC = new TableColumn<>("Seeker Name");
        bnameC.setCellValueFactory(new PropertyValueFactory<>("seekersname"));

        TableColumn<bean, String> traderC = new TableColumn<>("Trader Contact");
        traderC.setCellValueFactory(new PropertyValueFactory<>("traderscontact"));

        TableColumn<bean, String> snameC = new TableColumn<>("Seller Name");
        snameC.setCellValueFactory(new PropertyValueFactory<>("tradersname"));

        TableColumn<bean, String> dorC = new TableColumn<>("Registration Date");
        dorC.setCellValueFactory(new PropertyValueFactory<>("dateofregister"));

        TableColumn<bean, String> dodC = new TableColumn<>("Deal Date");
        dodC.setCellValueFactory(new PropertyValueFactory<>("dateofdeal"));

        TableColumn<bean, String> totalC = new TableColumn<>("Total Amount");
        totalC.setCellValueFactory(new PropertyValueFactory<>("totalamount"));

        TableColumn<bean, String> advanceC = new TableColumn<>("Advance Payment");
        advanceC.setCellValueFactory(new PropertyValueFactory<>("advancedpayment"));

        TableColumn<bean, String> balanceC = new TableColumn<>("Pending Balance");
        balanceC.setCellValueFactory(new PropertyValueFactory<>("balancedpayment"));

        TableColumn<bean, String> commC = new TableColumn<>("Commission");
        commC.setCellValueFactory(new PropertyValueFactory<>("commissionengrossed"));

        TableColumn<bean, String> corpC = new TableColumn<>("Corporation No");
        corpC.setCellValueFactory(new PropertyValueFactory<>("corporationno"));

        TableColumn<bean, String> statusC = new TableColumn<>("Status");
        statusC.setCellValueFactory(cellData -> new SimpleStringProperty("Pending"));

        pendingbalancetable.getColumns().addAll(ridC, seekerC, bnameC, traderC, snameC,
                dorC, dodC, totalC, advanceC, balanceC, corpC, commC, statusC);
    }
}
