package repository;

import model.CustomerModel;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface CustomerManagementRepository {
    ResultSet getAll() throws SQLException;
    boolean addCustomer(CustomerModel  customer) throws SQLException;
    boolean deleteCustomer(String id) throws SQLException;
    boolean updateCustomer(CustomerModel customer) throws SQLException;
}
