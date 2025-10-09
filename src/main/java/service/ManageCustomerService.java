package service;

import com.mysql.cj.util.StringInspector;
import javafx.collections.ObservableList;
import model.CustomerModel;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface ManageCustomerService {
    ObservableList<CustomerModel> getAll() throws SQLException;
    boolean addCustomer(CustomerModel customer) throws SQLException;
    boolean deleteCustomer(String id) throws SQLException;
    boolean updateCustomer(CustomerModel customerModel) throws SQLException;
}
