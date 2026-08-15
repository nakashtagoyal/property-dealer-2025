module com.example.property
{
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;

    opens com.example.property to javafx.fxml;
    exports com.example.property;

    exports com.example.property.customerreg;
    opens com.example.property.customerreg to javafx.fxml;
    //opens com.example.property.customerregg to javafx.fxml;

    exports com.example.property.listproperty;
    opens com.example.property.listproperty to javafx.fxml;

    exports com.example.property.buyerinterest;
    opens com.example.property.buyerinterest to javafx.fxml;

    exports com.example.property.dealsmatured;
    opens com.example.property.dealsmatured to javafx.fxml;

    exports com.example.property.dealfinal;
    opens com.example.property.dealfinal to javafx.fxml;

    exports com.example.property.search;
    opens com.example.property.search to javafx.fxml;

    exports com.example.property.customertable;
    opens com.example.property.customertable to javafx.fxml;

    exports com.example.property.amountstatustable;
    opens com.example.property.amountstatustable to javafx.fxml;

    exports com.example.property.propertylisttable;
    opens com.example.property.propertylisttable to javafx.fxml;

    exports com.example.property.charts;
    opens com.example.property.charts to javafx.fxml;

    exports com.example.property.pricechart;
    opens com.example.property.pricechart to javafx.fxml;

    exports com.example.property.areachart;
    opens com.example.property.areachart to javafx.fxml;

    exports com.example.property.dashboard;
    opens com.example.property.dashboard to javafx.fxml;

    exports com.example.property.login;
    opens com.example.property.login to javafx.fxml;

}