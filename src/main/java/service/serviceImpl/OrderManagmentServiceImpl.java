package service.serviceImpl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.OrderDetails;
import model.OrderList;
import model.Orders;
import repository.OrderManageRepository;
import repository.repositoryImpl.OrderManageRepositoryImpl;
import service.OrderManagementService;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManagmentServiceImpl implements OrderManagementService {
    OrderManageRepository orderManageRepository=new OrderManageRepositoryImpl();
    @Override
    public String getCustomerName(String CustId) {
        try {
            ResultSet resultSet=orderManageRepository.getCustomerName(CustId);
            if(resultSet.next()){
                return resultSet.getString("CustName");
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getLastOrderId() throws SQLException {
         ResultSet resultSet=orderManageRepository.getLastOrderId();
        int number=0;
         if (resultSet.next()){
            String orderId= resultSet.getString("OrderID").substring(1);
            number=Integer.parseInt(orderId);
         }
        return String.format("D%03d",++number);
    }

    @Override
    public String searchItemCode(String itemCode) throws SQLException {
        ResultSet resultSet=orderManageRepository.searchItemCode(itemCode);
        if (resultSet.next()){
            return resultSet.getString("UnitPrice").toString();
        }
        return null;
    }

    @Override
    public boolean placeOrder(ObservableList<Orders> orders, String cusId, String date) throws SQLException {
        return orderManageRepository.placeOrder(orders,cusId,date);
    }

    @Override
    public ObservableList<OrderDetails> getAll() throws SQLException {
        ResultSet resultSet=orderManageRepository.getAll();
        ObservableList<OrderDetails> orderDetails= FXCollections.observableArrayList();
        while (resultSet.next()){
            orderDetails.add(new OrderDetails(
                    resultSet.getString("OrderID"),
                    resultSet.getString("ItemCode"),
                    resultSet.getInt("OrderQTY"),
                    resultSet.getDouble("Discount")
            ));
        }
        return orderDetails;
    }

    @Override
    public ObservableList<OrderList> getAllOrderList() throws SQLException {
        ResultSet resultSet=orderManageRepository.getAllOrderList();
        ObservableList<OrderList> orderList= FXCollections.observableArrayList();
        while (resultSet.next()){
            orderList.add(new OrderList(
                    resultSet.getString("OrderID"),
                    resultSet.getString("OrderDate"),
                    resultSet.getString("CustId")
            ));
        }
        return orderList;
    }

}
