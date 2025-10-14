package service.serviceImpl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Customer;
import repository.repositoryImpl.CustomerManageRepositoryImpl;
import repository.CustomerManagementRepository;
import service.ManageCustomerService;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ManageCustomerServiceImpl implements ManageCustomerService {
    CustomerManagementRepository  customerManagementRepository= new CustomerManageRepositoryImpl();
    @Override
    public ObservableList<Customer> getAll() throws SQLException {
        ResultSet resultSet=customerManagementRepository.getAll();
        ObservableList<Customer> customerList= FXCollections.observableArrayList();
        while (resultSet.next()){
            customerList.add(new Customer(
                    resultSet.getString("CustID"),
                    resultSet.getString("CustTitle"),
                    resultSet.getString("CustName"),
                    resultSet.getDate("DOB").toString(),
                    resultSet.getDouble("salary"),
                    resultSet.getString("CustAddress"),
                    resultSet.getString("City"),
                    resultSet.getString("Province"),
                    resultSet.getString("PostalCode")
            ));
        }
    return customerList;
    }

    @Override
    public boolean addCustomer(Customer customer) throws SQLException {
        return customerManagementRepository.addCustomer(customer);
    }

    @Override
    public boolean deleteCustomer(String id) throws SQLException {
        return customerManagementRepository.deleteCustomer(id);
    }

    @Override
    public boolean updateCustomer(Customer customer) throws SQLException {
        return customerManagementRepository.updateCustomer(customer);
    }
}
