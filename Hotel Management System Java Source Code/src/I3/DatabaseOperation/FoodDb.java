/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package I3.DatabaseOperation;

import I3.Classes.Food;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Faysal Ahmed
 */
public class FoodDb {
    
    Connection conn = DataBaseConnection.connectTODB();
    PreparedStatement statement = null;
    ResultSet result = null;
    
     public void insertFood(Food food) {
        try {
            String insertFood = "insert into food(name, price) values(?, ?)";
            statement = conn.prepareStatement(insertFood);
            statement.setString(1, food.getName());
            statement.setDouble(2, food.getPrice());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully inserted a new Food Type");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "InsertQuery of Food Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public ResultSet getFoods() {
        try {
            String query = "select * from food";
            statement = conn.prepareStatement(query);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning all food DB Operation");
        }

        return result;
    }

    public void updateFood(Food food) {
        try {
            String updateFood = "update food set name = ?, price = ? where food_id = ?";
            statement = conn.prepareStatement(updateFood);
            statement.setString(1, food.getName());
            statement.setDouble(2, food.getPrice());
            statement.setInt(3, food.getFood_id());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully updateFood ");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "updateFood of Food Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public void deleteFood(int foodId) {
        try {
            String deleteQuery = "delete from food where food_id = ?";
            statement = conn.prepareStatement(deleteQuery);
            statement.setInt(1, foodId);
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Deleted food");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "Delete query FOod Failed");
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
