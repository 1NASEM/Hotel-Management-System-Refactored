/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package I3.DatabaseOperation;

import I3.Classes.Item;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Faysal Ahmed
 */
public class ItemDb {
    Connection conn = DataBaseConnection.connectTODB();
    PreparedStatement statement = null;
    ResultSet result = null;
    
    public void insertItem(Item item) {
        try {
            String insertItem = "insert into item(name, description, price) values(?, ?, ?)";
            statement = conn.prepareStatement(insertItem);
            statement.setString(1, item.getItem_name());
            statement.setString(2, item.getDescription());
            statement.setDouble(3, item.getPrice());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully inserted a new insertItem");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "InsertQuery of insertItem Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public void updateItem(Item item) {
        try {
            String updateItem = "update item set name = ?, price = ?, description = ? where item_id = ?";
            statement = conn.prepareStatement(updateItem);
            statement.setString(1, item.getItem_name());
            statement.setDouble(2, item.getPrice());
            statement.setString(3, item.getDescription());
            statement.setInt(4, item.getItem_id());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully updateitem ");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "Update Item failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public ResultSet getItems() {
        try {
            String query = "select * from item";
            statement = conn.prepareStatement(query);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning all item DB Operation");
        }

        return result;
    }

    public void deleteItem(int itemId) {
        try {
            String deleteQuery = "delete from item where item_id = ?";
            statement = conn.prepareStatement(deleteQuery);
            statement.setInt(1, itemId);
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Deleted item");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "Delete query Item Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }
    
    public void flushAll()
    {
        try
        {
            if (statement != null) {
                statement.close();
            }
            if (result != null) {
                result.close();
            }
        }
        catch(SQLException ex)
        {
            System.err.print(ex.toString()+" >> CLOSING DB");
        }
    }
    
    private void flushStatmentOnly()
    {
        try
        {
            if (statement != null) {
                statement.close();
            }
        }
        catch(SQLException ex)
        {
            System.err.print(ex.toString()+" >> CLOSING DB");
        }
    }
    
}
