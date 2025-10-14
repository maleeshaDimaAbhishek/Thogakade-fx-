package repository.repositoryImpl;

import db.DBConnection;
import model.Item;
import repository.ItemManagmentRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementRepositoryImpl implements ItemManagmentRepository {
    Connection connection;

    {
        connection = DBConnection.getInstance().getConnection();
    }
    @Override
    public ResultSet getAll() throws SQLException {
        return connection.prepareStatement("Select * FROM Item;").executeQuery();
    }

    @Override
    public boolean addItem(Item item) throws SQLException {
        PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO Item(ItemCode,Description,PackSize,UnitPrice,QtyOnHand) VALUES(?,?,?,?,?);");
        preparedStatement.setObject(1,item.getItemCode());
        preparedStatement.setObject(2,item.getDescription());
        preparedStatement.setObject(3,item.getPackSize());
        preparedStatement.setObject(4,item.getUnitPrice());
        preparedStatement.setObject(5,item.getQuantity());
        return preparedStatement.executeUpdate()>0;
    }

    @Override
    public boolean deleteItem(String itemCode) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM Item WHERE ItemCode = ?;");
        preparedStatement.setObject(1,itemCode);
        return preparedStatement.executeUpdate()>0;
    }

    @Override
    public boolean updateItem(Item item) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("UPDATE Item SET Description = ?, PackSize = ?, UnitPrice = ?, QtyOnHand =? WHERE ItemCode = ?;");

        preparedStatement.setObject(1,item.getDescription());
        preparedStatement.setObject(2,item.getPackSize());
        preparedStatement.setObject(3,item.getUnitPrice());
        preparedStatement.setObject(4,item.getQuantity());
        preparedStatement.setObject(5,item.getItemCode());
        return preparedStatement.executeUpdate()>0;
    }
}
