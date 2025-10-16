package controller;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.OrderDetails;
import service.OrderManagementService;
import service.serviceImpl.OrderManagmentServiceImpl;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class OrderDetailsFormController implements Initializable {
    OrderManagementService orderManagementService=new OrderManagmentServiceImpl();
    @FXML
    private TableColumn<?, ?> ItemCode;

    @FXML
    private TableColumn<?, ?> Quantity;

    @FXML
    private TableColumn<?, ?> discount;

    @FXML
    private TableColumn<?, ?> orderId;

    @FXML
    private TableView<OrderDetails> tblOrderDetails;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            ObservableList<OrderDetails> orderDetails=orderManagementService.getAll();
            tblOrderDetails.setItems(orderDetails);
            orderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
            ItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
            Quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            discount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
