package service.serviceImpl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Item;
import repository.repositoryImpl.ItemManagementRepositoryImpl;
import repository.ItemManagmentRepository;
import service.ItemManagementService;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementServiceImpl implements ItemManagementService {
    ItemManagmentRepository itemManagmentRepository=new ItemManagementRepositoryImpl();
    @Override
    public ObservableList<Item> getAll() throws SQLException {
        ResultSet resultSet=itemManagmentRepository.getAll();
        ObservableList<Item> itemList= FXCollections.observableArrayList();
        while (resultSet.next()){
            itemList.add(new Item(
                    resultSet.getString("ItemCode"),
                    resultSet.getString("Description"),
                    resultSet.getString("PackSize"),
                    resultSet.getDouble("UnitPrice"),
                    resultSet.getInt("QtyOnHand")
            ));
        }
        return itemList;
    }

    @Override
    public boolean addIten(Item item) throws SQLException {
        return itemManagmentRepository.addItem(item);
    }

    @Override
    public boolean deleteItem(String itemCode) throws SQLException {
        return itemManagmentRepository.deleteItem(itemCode);
    }

    @Override
    public boolean updateItem(Item item) throws SQLException {
       return itemManagmentRepository.updateItem(item);
    }
}
