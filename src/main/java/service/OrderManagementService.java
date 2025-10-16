package service;

import javafx.collections.ObservableList;
import model.OrderDetails;
import model.OrderList;
import model.Orders;

import java.sql.SQLException;

public interface OrderManagementService {
     String getCustomerName(String text);

    String getLastOrderId() throws SQLException;

    String searchItemCode(String text) throws SQLException;

    boolean placeOrder(ObservableList<Orders> orders, String text, String text1) throws SQLException;

    ObservableList<OrderDetails> getAll() throws SQLException;

    ObservableList<OrderList> getAllOrderList() throws SQLException;
}
