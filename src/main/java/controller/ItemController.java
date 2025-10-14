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
import model.Item;
import service.ItemManagementService;
import service.serviceImpl.ItemManagementServiceImpl;

import javax.swing.*;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ItemController implements Initializable {
    ItemManagementService itemManagementService=new ItemManagementServiceImpl();
    ObservableList<Item> itemList= FXCollections.observableArrayList();
    @FXML
    private TableColumn<?, ?> Quantity;

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<?, ?> description;

    @FXML
    private TableColumn<?, ?> itemCode;

    @FXML
    private TableColumn<?, ?> packSize;

    @FXML
    private TableView<Item> tblItem;

    @FXML
    private TextField txtDescription;

    @FXML
    private TextField txtItemCode;

    @FXML
    private TextField txtPackSize;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtUnitPrice;

    @FXML
    private TableColumn<?, ?> unitPrice;

    @FXML
    void btnAddOnAction(ActionEvent event) throws SQLException {
        if (txtItemCode.getText().isEmpty()||txtDescription.getText().isEmpty()||txtUnitPrice.getText().isEmpty()||txtUnitPrice.getText().isEmpty()||txtQuantity.getText().isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "Fill the Field",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        try {
            if(itemManagementService.addIten(new Item(
                    txtItemCode.getText(),
                    txtDescription.getText(),
                    txtPackSize.getText(),
                    Double.parseDouble(txtUnitPrice.getText()),
                    Integer.parseInt(txtQuantity.getText())
            ))){
                JOptionPane.showMessageDialog(
                        null,
                        "Item Added Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
            else {
                JOptionPane.showMessageDialog(
                        null,
                        "Faild Add Item",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        loadData();
        clearTextAreas();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException {
        try {
            if(txtItemCode.getText().isEmpty()){
                JOptionPane.showMessageDialog(
                        null,
                        "Enter Item Code",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            if(itemManagementService.deleteItem(txtItemCode.getText()));{
                JOptionPane.showMessageDialog(
                        null,
                        "Item Delete Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Faild To Delete Item",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            throw new RuntimeException(e);
        }
        loadData();
        clearTextAreas();
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) throws SQLException {
        if (txtItemCode.getText().isEmpty()||txtDescription.getText().isEmpty()||txtUnitPrice.getText().isEmpty()||txtUnitPrice.getText().isEmpty()||txtQuantity.getText().isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "Fill the Field",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if(itemManagementService.updateItem(new Item(
                txtItemCode.getText(),
                txtDescription.getText(),
                txtPackSize.getText(),
                Double.parseDouble(txtUnitPrice.getText()),
                Integer.parseInt(txtQuantity.getText())
        ))){
            JOptionPane.showMessageDialog(
                    null,
                    "Item Update Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
        else {
            JOptionPane.showMessageDialog(
                    null,
                    "Faild Update Item",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        loadData();
        clearTextAreas();
            }
    private void loadData() throws SQLException {
        itemList.clear();
        tblItem.setItems(itemManagementService.getAll());
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            itemList=itemManagementService.getAll();
            itemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
            description.setCellValueFactory(new PropertyValueFactory<>("description"));
            packSize.setCellValueFactory(new PropertyValueFactory<>("packSize"));
            unitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
            Quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            loadData();
            tblItem.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldValue, newValue) -> {
                if(newValue != null) {
                    txtItemCode.setText(newValue.getItemCode());
                    txtDescription.setText(newValue.getDescription());
                    txtPackSize.setText(newValue.getPackSize());
                    txtUnitPrice.setText(String.valueOf(newValue.getUnitPrice()));
                    txtQuantity.setText(String.valueOf(newValue.getQuantity()));
                }
            }));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private void clearTextAreas(){
        txtItemCode.setText("");
        txtDescription.setText("");
        txtPackSize.setText("");
        txtUnitPrice.setText("");
        txtQuantity.setText("");
    }
}
