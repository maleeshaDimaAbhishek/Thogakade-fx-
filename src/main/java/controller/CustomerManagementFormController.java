package controller;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerModel;
import service.ManageCustomerService;
import service.ManageCustomerServiceImpl;

import javax.swing.*;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.ResourceBundle;

public class CustomerManagementFormController implements Initializable {
    ManageCustomerService manageCustomerService=new ManageCustomerServiceImpl();
    ObservableList<CustomerModel> customerList= FXCollections.observableArrayList();
    @FXML
    private TableColumn<?, ?> Address;

    @FXML
    private TableColumn<?, ?> City;

    @FXML
    private TableColumn<?, ?> DOB;

    @FXML
    private TableColumn<?, ?> Name;

    @FXML
    private TableColumn<?, ?> Province;

    @FXML
    private TableColumn<?, ?> Salary;

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<?, ?> custId;

    @FXML
    private TableColumn<?, ?> postalCode;

    @FXML
    private TableView<CustomerModel> tblCustomer;

    @FXML
    private TableColumn<?, ?> title;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtDOB;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPostalCode;

    @FXML
    private TextField txtProvince;

    @FXML
    private TextField txtSalary;

    @FXML
    private TextField txtTitle;

    @FXML
    void btnAddOnAction(ActionEvent event) throws SQLException {
        try {
            // Get all input values
            String id = txtId.getText().trim();
            String title = txtTitle.getText().trim();
            String name = txtName.getText().trim();
            String DOB = txtDOB.getText().trim();
            String salaryText = txtSalary.getText().trim();
            String address = txtAddress.getText().trim();
            String city = txtCity.getText().trim();
            String province = txtProvince.getText().trim();
            String postalCode = txtPostalCode.getText().trim();

            // Validate all fields are filled (using AND, not OR!)
            if (id.isEmpty() || title.isEmpty() || name.isEmpty() || DOB.isEmpty() ||
                    salaryText.isEmpty() || address.isEmpty() || city.isEmpty() ||
                    province.isEmpty() || postalCode.isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Fill All the Fields",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return; // Exit the method
            }

            // Parse salary after validation
            Double salary = Double.parseDouble(salaryText);

            // Add customer
            boolean result = manageCustomerService.addCustomer(new CustomerModel(
                    id,
                    title,
                    name,
                    DOB,
                    salary,
                    address,
                    city,
                    province,
                    postalCode
            ));

            // Show result
            if (result) {
                JOptionPane.showMessageDialog(
                        null,
                        "Customer Added Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                clearTextAreas(); // Optional: Clear fields after success
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Failed to Add Customer!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter a valid number for salary!",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "An error occurred: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
        clearTextAreas();
        loadItem();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            if (txtId.getText().isEmpty()){
                JOptionPane.showMessageDialog(
                        null,
                        "Fill the Field",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }else {
                manageCustomerService.deleteCustomer(txtId.getText());
                loadItem();
                clearTextAreas();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //update customer
    @FXML
    void btnUpdateOnAction(ActionEvent event) throws SQLException {
        String id = txtId.getText().trim();
        String title = txtTitle.getText().trim();
        String name = txtName.getText().trim();
        String DOB = txtDOB.getText().trim();
        String salaryText = txtSalary.getText().trim();
        String address = txtAddress.getText().trim();
        String city = txtCity.getText().trim();
        String province = txtProvince.getText().trim();
        String postalCode = txtPostalCode.getText().trim();
        //check empty text area
        if(id.isEmpty() || title.isEmpty() || name.isEmpty() || DOB.isEmpty() ||
                salaryText.isEmpty() || address.isEmpty() || city.isEmpty() ||
                province.isEmpty() || postalCode.isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "Fill the Field",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        Double salary = Double.parseDouble(salaryText);
            boolean resullt;
            try {
                 resullt=manageCustomerService.updateCustomer(new CustomerModel(id,title,name,DOB,salary,address,city,province,postalCode));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            if(resullt){
                JOptionPane.showMessageDialog(
                        null,
                        "Customer Update Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }else{
                JOptionPane.showMessageDialog(
                        null,
                        "Fail to Update",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        loadItem();
        clearTextAreas();

    }
    private void loadItem() throws SQLException {
        customerList.clear();
        tblCustomer.setItems(manageCustomerService.getAll());
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {

            customerList=manageCustomerService.getAll();
            custId.setCellValueFactory(new PropertyValueFactory<>("id"));
            title.setCellValueFactory(new PropertyValueFactory<>("title"));
            Name.setCellValueFactory(new PropertyValueFactory<>("name"));
            DOB.setCellValueFactory(new PropertyValueFactory<>("DOB"));
            Salary.setCellValueFactory(new PropertyValueFactory<>("salary"));
            Address.setCellValueFactory(new PropertyValueFactory<>("address"));
            City.setCellValueFactory(new PropertyValueFactory<>("city"));
            Province.setCellValueFactory(new PropertyValueFactory<>("province"));
            postalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));
            loadItem();
            tblCustomer.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldValue, newValue) -> {
                if(newValue != null) {
                    txtId.setText(newValue.getId());
                    txtTitle.setText(newValue.getTitle());
                    txtName.setText(newValue.getName());
                    txtDOB.setText(String.valueOf(newValue.getDOB()));
                    txtSalary.setText(String.valueOf(newValue.getSalary()));
                    txtAddress.setText(newValue.getAddress());
                    txtCity.setText(newValue.getCity());
                    txtProvince.setText(newValue.getProvince());
                    txtPostalCode.setText(newValue.getPostalCode());
                }
            }));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private void clearTextAreas(){
        txtId.setText("");
        txtTitle.setText("");
        txtName.setText("");
        txtDOB.setText("");
        txtSalary.setText("");
        txtAddress.setText("");
        txtPostalCode.setText("");
        txtProvince.setText("");
        txtCity.setText("");
    }
}
