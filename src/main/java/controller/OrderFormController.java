package controller;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Orders;
import service.OrderManagementService;
import service.serviceImpl.OrderManagmentServiceImpl;

import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.ResourceBundle;

public class OrderFormController implements Initializable {
    OrderManagementService orderManagementService=new OrderManagmentServiceImpl();
    ObservableList<Orders> orders= FXCollections.observableArrayList();
    Stage viewOrderDetails=new Stage();
    Stage viewOrdersList=new Stage();
    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnNewCustomer;

    @FXML
    private JFXButton btnPlaceOrder;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private JFXButton btnViewOrderDetails;

    @FXML
    private TableColumn<?, ?> tblDiscount;

    @FXML
    private TableColumn<?, ?> tblItemCode;

    @FXML
    private TableColumn<?, ?> tblOrderId;

    @FXML
    private TableView<Orders> tblOrders;

    @FXML
    private TableColumn<?, ?> tblQuantity;

    @FXML
    private TableColumn<?, ?> tblTotal;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtCustomerName;

    @FXML
    private TextField txtDate;

    @FXML
    private TextField txtItemCode;

    @FXML
    private TextField txtOrderId;

    @FXML
    private TextField txtQuantity;

    Stage newCustomer=new Stage();

    @FXML
    void btnAddOnAction(ActionEvent event) throws IOException, SQLException {
        String unitPrice=orderManagementService.searchItemCode(txtItemCode.getText());
            if (unitPrice!=null){
                double IntunitPrice=Double.parseDouble(unitPrice);
                for (Orders order : orders) {
                    if(order.getItemCode().equals(txtItemCode.getText())){
                        order.setQuantity(Integer.parseInt(txtQuantity.getText())+order.getQuantity());
                        order.setTotal(IntunitPrice * order.getQuantity());
                        loadTable();
                        clearTextArea();
                        tblOrders.refresh();
                        return;
                    }
                }

                orders.add(new Orders(
                        txtOrderId.getText(),
                        txtItemCode.getText(),
                        Integer.parseInt(txtQuantity.getText()),
                        0.0,
                        IntunitPrice*Integer.parseInt(txtQuantity.getText())
                ));
                clearTextArea();
                loadTable();

            }
            else {

                JOptionPane.showMessageDialog(
                        null,                        // Parent component (null = center of screen)
                        "Invalid Item Code!",    // Message
                        "Error",                     // Dialog title
                        JOptionPane.ERROR_MESSAGE    // Message type
                );
            }
    }
    private void loadTable(){
        tblOrders.setItems(orders);
        tblOrderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        tblItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        tblQuantity.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
        tblDiscount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        tblTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
    }
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        Iterator<Orders> iterator = orders.iterator();
        while (iterator.hasNext()) {
            Orders orders1 = iterator.next();
            if (orders1.getOrderId().equals(txtOrderId.getText())) {
                iterator.remove();
                JOptionPane.showMessageDialog(
                        null,
                        "Order Remove From Cart!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                loadTable();
                clearTextArea();
                return;
            }
        }


    }

    @FXML
    void btnNewCustomerOnAction(ActionEvent event) throws IOException {
        newCustomer.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/CustomerManagementForm.fxml"))));
        newCustomer.show();
    }

    @FXML
    void btnPlaceOrderOnAction(ActionEvent event) throws SQLException {
        boolean b= orderManagementService.placeOrder(orders,txtCustomerId.getText(),txtDate.getText());
        getLastOrderId();
        clearTextArea();
        int ordernumbr=Integer.parseInt(txtOrderId.getText().substring(1));
        txtOrderId.setText(String.format("D%03d",++ordernumbr));
        tblOrders.getItems().clear();
    }
    @FXML
    void btnViewOrderDetailsOnAction(ActionEvent event) throws IOException {
        viewOrderDetails.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/OrderDetailForm.fxml"))));
        viewOrderDetails.show();
    }
    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String name;
        name = orderManagementService.getCustomerName(txtCustomerId.getText());
        if (name==null){
            JOptionPane.showMessageDialog(
                    null,
                    "Customer Not Found! Click Add New Button",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtCustomerName.setText("");
            return;
        }
        txtCustomerName.setText(name);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtCustomerId.setOnAction(event -> btnSearchOnAction(event));
        try {
            txtOrderId.setText(getLastOrderId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        txtDate.setText(today.format(formatter));

        tblOrders.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldValue, newValue) -> {
            if(newValue != null) {
                txtOrderId.setText(newValue.getOrderId());
                txtItemCode.setText(newValue.getItemCode());
                txtQuantity.setText(String.valueOf(newValue.getQuantity()));
            }
        }));
    }
    private void clearTextArea(){
        txtQuantity.setText("");
        txtItemCode.setText("");
    }
    private String getLastOrderId() throws SQLException {
        return orderManagementService.getLastOrderId();
    }

    public void btnViewOrdersOnAction(ActionEvent actionEvent) throws IOException {
        viewOrdersList.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/OrderListForm.fxml"))));
        viewOrdersList.show();
    }
}
