package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class DashBoardFormController {
    Stage customerForm=new Stage();
    Stage itemForm=new Stage();
    Stage orderManage=new Stage();
    @FXML
    private Button btnManageCustomer;

    @FXML
    private Button btnManageItem;

    @FXML
    private Button btnManageOrderDetails;

    @FXML
    private Button btnManageOrders;

    @FXML
    void btnManageCustomerOnAction(ActionEvent event) {
        try {
            customerForm.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/CustomerManagementForm.fxml"))));
            customerForm.show();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,                        // Parent component (null = center of screen)
                    "Fail to open Customer Manager!",    // Message
                    "Error",                     // Dialog title
                    JOptionPane.ERROR_MESSAGE    // Message type
            );
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnManageItemOnAction(ActionEvent event) throws IOException {
        itemForm.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/ItemManagementForm.fxml"))));
        itemForm.show();
    }

    @FXML
    void btnManageOrderDetailsOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageOrdersOnAction(ActionEvent event) throws IOException {
        orderManage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/OrderForm.fxml"))));
        orderManage.show();
    }

}
