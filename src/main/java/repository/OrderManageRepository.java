package repository;

import javafx.collections.ObservableList;
import model.Orders;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface OrderManageRepository {
    ResultSet getCustomerName(String custId) throws SQLException;
    ResultSet getLastOrderId() throws SQLException;
    ResultSet searchItemCode(String itemCode) throws SQLException;

    boolean placeOrder(ObservableList<Orders> orders, String cusId, String date) throws SQLException;
    ResultSet getAll() throws SQLException;

    ResultSet getAllOrderList() throws SQLException;
}
