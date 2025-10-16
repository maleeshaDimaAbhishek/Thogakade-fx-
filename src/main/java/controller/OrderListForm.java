package controller;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.OrderList;
import service.OrderManagementService;
import service.serviceImpl.OrderManagmentServiceImpl;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class OrderListForm implements Initializable {
    OrderManagementService  orderManagementService=new OrderManagmentServiceImpl();
    @FXML
    private TableColumn<?, ?> tblCustomrtId;

    @FXML
    private TableView<OrderList> tblOrder;

    @FXML
    private TableColumn<?, ?> tblOrderDate;

    @FXML
    private TableColumn<?, ?> tblOrderId;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            ObservableList<OrderList> orderList=orderManagementService.getAllOrderList();
            tblOrder.setItems(orderList);
            tblOrderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
            tblOrderDate.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
            tblCustomrtId.setCellValueFactory(new PropertyValueFactory<>("custId"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
