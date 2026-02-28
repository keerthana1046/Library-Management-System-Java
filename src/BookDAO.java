import java.sql.*;


public class BookDAO {
    public void addBook(String name,String author){
        String query="INSERT INTO books(name,author) VALUES(?,?)";
        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setString(1,name);
                pst.setString(2,author);
                pst.executeUpdate();
                System.err.println("Book added successfully");

            }catch(Exception e){
                e.printStackTrace();
            }
    }

    public void viewBook(){
        String query="SELECT * from books";
        try(Connection conn=DatabaseConnection.getConnection();
            Statement stm=conn.createStatement();
            ResultSet rs=stm.executeQuery(query);){
                System.out.println("ID | NAME | AUTHOR | AVAILABILITY");
                while(rs.next()){
                    System.out.println(rs.getInt("id")+" | "+
                                        rs.getString("name")+" | "+
                                        rs.getString("author")+" | "+
                                    rs.getBoolean("is_available"));
                }
            }catch(Exception e){
                e.printStackTrace();
            }
    }

    public void deleteBook(int id){
        String query="delete from books where id=?";
        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query);){
                pst.setInt(1,id);
                int affected=pst.executeUpdate();

            if (affected > 0) {
            System.out.println("Book with ID " + id + " deleted successfully!");
            } else {
            System.out.println("No book found with ID: " + id);
            }
        }catch(Exception e){
            System.out.println("Error while deleting book: "+e.getMessage());
        }
    }

    public void updateBook(int id, String newName, String newAuthor){
        String query="UPDATE books SET name=?, author=? where id=?";
        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setString(1, newName);
                pst.setString(2,newAuthor);
                pst.setInt(3,id);

                int row=pst.executeUpdate();
                if(row>0){
                    System.out.println("Book updated Successfully");
                }
                else{
                    System.out.println("Book ID not found");
                }
            }
            catch(Exception e){
                e.printStackTrace();
            }
    }


    public void searchBook(String keyword){
        String query="select * from books where name like ?";

        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setString(1, "%"+ keyword+"%");
                ResultSet rs=pst.executeQuery();

                System.out.println("\n---- search Result----");
                while(rs.next()){
                    System.out.println("ID: "+rs.getInt("id")+ " | Title "+ rs.getString("name")+ " | Author: "+ rs.getString("author"));
                }
            }
            catch(Exception e){
                e.printStackTrace();
            }
    }
}
