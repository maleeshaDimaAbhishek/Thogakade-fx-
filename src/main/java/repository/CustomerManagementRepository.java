package repository;

import model.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface CustomerManagementRepository {
    ResultSet getAll() throws SQLException;
    boolean addCustomer(Customer customer) throws SQLException;
    boolean deleteCustomer(String id) throws SQLException;
    boolean updateCustomer(Customer customer) throws SQLException;
}
