package repository;

import model.Item;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface ItemManagmentRepository {
    ResultSet getAll() throws SQLException;
    boolean addItem(Item item) throws SQLException;
    boolean deleteItem(String itemCode) throws SQLException;
    boolean updateItem(Item item) throws SQLException;
}
