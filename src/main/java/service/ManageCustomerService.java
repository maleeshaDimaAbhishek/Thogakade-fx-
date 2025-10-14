package service;

import javafx.collections.ObservableList;
import model.Customer;

import java.sql.SQLException;

public interface ManageCustomerService {
    ObservableList<Customer> getAll() throws SQLException;
    boolean addCustomer(Customer customer) throws SQLException;
    boolean deleteCustomer(String id) throws SQLException;
    boolean updateCustomer(Customer customer) throws SQLException;
}
