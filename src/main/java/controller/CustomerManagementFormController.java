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

import java.net.URL;
import java.sql.SQLException;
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
    void btnAddOnAction(ActionEvent event) {

        manageCustomerService.addCustomer(new CustomerModel());
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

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
