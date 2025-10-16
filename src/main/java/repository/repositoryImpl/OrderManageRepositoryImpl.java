package repository.repositoryImpl;

import db.DBConnection;
import javafx.collections.ObservableList;
import model.Orders;
import repository.OrderManageRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManageRepositoryImpl implements OrderManageRepository {
    Connection connection;

    {
        connection = DBConnection.getInstance().getConnection();
    }
    @Override
    public ResultSet getCustomerName(String custId) throws SQLException {
        PreparedStatement preparedStatement=connection.prepareStatement("SELECT custName FROM Customer WHERE CustID = ?;");
        preparedStatement.setString(1,custId);
        return preparedStatement.executeQuery();
    }

    @Override
    public ResultSet getLastOrderId() throws SQLException {
        return connection.prepareStatement("SELECT OrderID FROM Orders ORDER BY OrderID DESC LIMIT 1;").executeQuery();
    }

    @Override
    public ResultSet searchItemCode(String itemCode) throws SQLException {
        PreparedStatement preparedStatement=connection.prepareStatement("SELECT UnitPrice FROM Item WHERE ItemCode = ?");
        preparedStatement.setString(1,itemCode);
        return preparedStatement.executeQuery();
    }

    @Override
    public boolean placeOrder(ObservableList<Orders> orders, String cusId, String date) throws SQLException {
        int chance=0;
        PreparedStatement preparedStatement = null;
        PreparedStatement preparedStatement1=null;
        PreparedStatement preparedStatement2=null;
        boolean result=false;
        for(Orders orders1:orders){
            if(chance==0){
                preparedStatement=connection.prepareStatement("INSERT INTO Orders(OrderID,OrderDate,CustID) VALUES(?,?,?);");
                preparedStatement.setObject(1,orders1.getOrderId());
                preparedStatement.setString(2,date);
                preparedStatement.setString(3,cusId);
                ++chance;
                preparedStatement.executeUpdate();
            }
            preparedStatement1=connection.prepareStatement("INSERT INTO OrderDetail(OrderID,ItemCode,OrderQTY,Discount) VALUES(?,?,?,?);");
            preparedStatement1.setObject(1,orders1.getOrderId());
            preparedStatement1.setString(2,orders1.getItemCode());
            preparedStatement1.setObject(3,orders1.getQuantity());
            preparedStatement1.setObject(4,orders1.getDiscount());

            preparedStatement2=connection.prepareStatement("UPDATE Item SET QtyOnHand = QtyOnHand - ? WHERE ItemCode = ?");
            preparedStatement2.setObject(1,orders1.getQuantity());
            preparedStatement2.setObject(2,orders1.getItemCode());
            result=preparedStatement1.executeUpdate()>0 && preparedStatement2.executeUpdate()>0;

        }
        chance=0;
        return result;

    }

    @Override
    public ResultSet getAll() throws SQLException {
        return connection.prepareStatement("Select * FROM OrderDetail;").executeQuery();
    }

    @Override
    public ResultSet getAllOrderList() throws SQLException {
        return connection.prepareStatement("Select * FROM Orders;").executeQuery();
    }
}
