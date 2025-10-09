package service;

import javafx.collections.ObservableList;
import model.CustomerModel;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface ManageCustomerService {
    ObservableList<CustomerModel> getAll() throws SQLException;
    boolean addCustomer(CustomerModel customer);
}
