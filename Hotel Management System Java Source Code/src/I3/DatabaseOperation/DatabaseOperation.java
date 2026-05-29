package I3.DatabaseOperation;
import I3.Classes.Food;
import I3.Classes.Item;
import I3.Classes.Room;
import I3.Classes.RoomFare;
import I3.Classes.UserInfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Faysal Ahmed
 */
public class DatabaseOperation {

    Connection conn = DataBaseConnection.connectTODB();
    PreparedStatement statement = null;
    ResultSet result = null;

    public void insertCustomer(UserInfo user) throws SQLException {
        try {
            String insertQuery = "insert into userInfo(name, address, phone, type) values(?, ?, ?, ?)";
            statement = conn.prepareStatement(insertQuery);
            statement.setString(1, user.getName());
            statement.setString(2, user.getAddress());
            statement.setString(3, user.getPhone_no());
            statement.setString(4, user.getType());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully inserted new Customer");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "InsertQuery Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public void updateCustomer(UserInfo user) {
        try {
            String updateQuery = "update userInfo set name = ?, address = ?, phone = ?, type = ? where user_id = ?";
            statement = conn.prepareStatement(updateQuery);
            statement.setString(1, user.getName());
            statement.setString(2, user.getAddress());
            statement.setString(3, user.getPhone_no());
            statement.setString(4, user.getType());
            statement.setInt(5, user.getCustomer_id());
            statement.executeUpdate();

            JOptionPane.showMessageDialog(null, "successfully updated new Customer");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "Update query Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public void deleteCustomer(int userId) throws SQLException {
        try {
            String deleteQuery = "delete from userInfo where user_id = ?";
            statement = conn.prepareStatement(deleteQuery);
            statement.setInt(1, userId);
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Deleted user");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n" + "Delete query Failed");
        }
        finally
        {
            flushStatmentOnly();
        }
    }

    public ResultSet getAllCustomer() {
        try {
            String query = "select * from userInfo";
            statement = conn.prepareStatement(query);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning all customer DB Operation");
        }

        return result;
    }

    public ResultSet searchUser(String user) {
        try {
            String query = "select user_id, name, address from userInfo where name like ?";
            statement = conn.prepareStatement(query);
            statement.setString(1, "%" + user + "%");
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from search user function");
        }
        return result;
    }
    
    public ResultSet searchAnUser(int id)
    {
        try {
            String query = "select * from userInfo where user_id = ?";
            statement = conn.prepareStatement(query);
            statement.setInt(1, id);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning AN user function");
        }
        return result;
    }

    public ResultSet getAvailableRooms(long check_inTime)
    {
       try {
            String query = "SELECT room_no FROM room LEFT OUTER JOIN booking ON room.room_no = booking.booking_room WHERE booking.booking_room is null or ? < booking.check_in or booking.check_out < ? group by room.room_no order by room_no";
            statement = conn.prepareStatement(query);
            statement.setLong(1, check_inTime);
            statement.setLong(2, check_inTime);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning free rooms from getAvailable func.");
        }
        return result;
    }
    
    public ResultSet getBookingInfo(long start_date, long end_date,String roomNo)
    {
        try {
            String query = "select * from booking where booking_room = ? AND ("
                    + "( check_in <= ? and ( check_out = 0 or check_out <= ? ) ) or"
                    + "( check_in > ? and check_out < ? ) or"
                    + "( check_in <= ? and ( check_out = 0 or check_out > ? ) ) )";
            statement = conn.prepareStatement(query);
            statement.setString(1, roomNo);
            statement.setLong(2, start_date);
            statement.setLong(3, end_date);
            statement.setLong(4, start_date);
            statement.setLong(5, end_date);
            statement.setLong(6, end_date);
            statement.setLong(7, end_date);
            result = statement.executeQuery();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning booking info between two specific days");
        }
        return result;
    }
    
    public int getCustomerId(UserInfo user)
    { 
        int id = -1;
        try {
            String query = "select user_id from userInfo where name = ? and phone = ?";
            statement = conn.prepareStatement(query);
            statement.setString(1, user.getName());
            statement.setString(2, user.getPhone_no());
            result = statement.executeQuery();
            if (result.next()) {
                id = result.getInt("user_id");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString() + "\n error coming from returning AN user function");
        }
       
        return id;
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
