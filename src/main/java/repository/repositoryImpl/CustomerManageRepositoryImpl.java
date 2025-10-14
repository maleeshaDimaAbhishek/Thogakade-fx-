package repository.repositoryImpl;

import db.DBConnection;
import model.Customer;
import repository.CustomerManagementRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerManageRepositoryImpl implements CustomerManagementRepository {
    Connection connection;

    {
        connection = DBConnection.getInstance().getConnection();
    }
    public ResultSet getAll() throws SQLException {
        return connection.prepareStatement("Select * FROM Customer;").executeQuery();

    }

    @Override
    public boolean addCustomer(Customer customer) throws SQLException {
        PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO Customer(CustID,CustTitle,CustName,DOB,salary,CustAddress,City,Province,PostalCode) VALUES(?,?,?,?,?,?,?,?,?);");
        preparedStatement.setObject(1,customer.getId());
        preparedStatement.setObject(2,customer.getTitle());
        preparedStatement.setObject(3,customer.getName());
        preparedStatement.setObject(4,customer.getDOB());
        preparedStatement.setObject(5,customer.getSalary());
        preparedStatement.setObject(6,customer.getAddress());
        preparedStatement.setObject(7,customer.getCity());
        preparedStatement.setObject(8,customer.getProvince());
        preparedStatement.setObject(9,customer.getPostalCode());
        return preparedStatement.executeUpdate()>0;
    }
    @Override
    public boolean deleteCustomer(String id) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM Customer WHERE CustID = ?;");
        preparedStatement.setObject(1,id);
        if(preparedStatement.executeUpdate()>0){
            return true;
        }
        return false;
    }
    @Override
    public boolean updateCustomer(Customer customer) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("UPDATE Customer SET CustTitle = ?, CustName = ?, DOB = ?, salary =?, CustAddress=?, City=? ,Province=?, PostalCode=?  WHERE CustID = ?;");

        preparedStatement.setObject(1,customer.getTitle());
        preparedStatement.setObject(2,customer.getName());
        preparedStatement.setObject(3,customer.getDOB());
        preparedStatement.setObject(4,customer.getSalary());
        preparedStatement.setObject(5,customer.getAddress());
        preparedStatement.setObject(6,customer.getCity());
        preparedStatement.setObject(7,customer.getProvince());
        preparedStatement.setObject(8,customer.getPostalCode());
        preparedStatement.setObject(9,customer.getId());
        return preparedStatement.executeUpdate()>0;
    }
}
