import java.sql.*;
import java.util.*;


public class UserDAO{
    public String login(int id, String password){
        String query = "SELECT role FROM users WHERE id = ? AND password = ?";
        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setInt(1,id);
                pst.setString(2, password);
                ResultSet rs=pst.executeQuery();
                if(rs.next()){
                    return rs.getString("role");
                }


            }
            catch(Exception e){
                e.printStackTrace();
            }
            return null;

    }

    public void addUser(User user){
        String query="insert into users (name,email,contact) values(?,?,?)";

        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
            pst.setString(1,user.getName());
            pst.setString(2,user.getEmail());
            pst.setString(3, user.getContact());
            pst.executeUpdate();
            System.out.println("User added successfully!");
        }
        catch(Exception e){
                System.out.println("Error adding user: " + e.getMessage());
            }
    }

    public List<User> viewUsers(){
        List<User> userList=new ArrayList<>();
        String query="SELECT * from users";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(query)) {
            
            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("contact")
                );
                userList.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userList;
    }

    public void deleteUser(int id){
        String query="delete from users where id=?";
        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setInt(1,id);
                int row=pst.executeUpdate();

                if(row>0){
                    System.out.println("User detleted successfully");
                }
                else{
                    System.out.println("User Not Found");
                }
            }catch(Exception e){
                e.printStackTrace();
            }
    }

    public void updateUser(User user){
        String query="update users set name=?,email=?,contact=? where id=?";
         try(Connection conn= DatabaseConnection.getConnection();
             PreparedStatement pst=conn.prepareStatement(query)){
                pst.setString(1,user.getName());
                pst.setString(2,user.getEmail());
                pst.setString(3,user.getContact());
                //pst.setInt(4,user.getId());

                int row=pst.executeUpdate();
                if(row>0){
                    System.out.println("User details updated successfully");
                }
                else{
                    System.out.println("User ID not found");
                }
             }
             catch(Exception e){
                System.out.println("Error updating user: " + e.getMessage());
             }
    }
}