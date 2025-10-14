package service;

import javafx.collections.ObservableList;
import model.Item;

import java.sql.SQLException;

public interface ItemManagementService {
    ObservableList<Item> getAll() throws SQLException;
    boolean addIten(Item item) throws SQLException;
    boolean deleteItem(String itemCode) throws SQLException;
    boolean updateItem(Item item) throws SQLException;
}
