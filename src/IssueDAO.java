import java.sql.*;
import java.time.LocalDate;

public class IssueDAO {
    public void issueBook(int bookId, int userId) {
        String checkAvailability = "select is_available from books where id=?";
        String issueQuery = "insert into issued_books (book_id, user_id, issue_date) values(?, ?, ?)";
        String updateBookQuery = "update books set is_available = false where id=?";

        try (Connection conn = DatabaseConnection.getConnection()) {
           
            PreparedStatement pst1 = conn.prepareStatement(checkAvailability);
            pst1.setInt(1, bookId);
            ResultSet rs = pst1.executeQuery();

            if (rs.next() && rs.getBoolean("is_available")) {
               
                PreparedStatement pst2 = conn.prepareStatement(issueQuery);
                pst2.setInt(1, bookId); 
                pst2.setInt(2, userId); 
                pst2.setDate(3, java.sql.Date.valueOf(LocalDate.now())); 
                pst2.executeUpdate();

                PreparedStatement pst3 = conn.prepareStatement(updateBookQuery);
                pst3.setInt(1, bookId);
                pst3.executeUpdate();

                System.out.println("Book issued Successfully");
            } else {
                System.out.println("Sorry, this book is already borrowed or does not exist.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   public void returnBook(int bookId, int userId) {
    String selectDate = "select issue_date from issued_books where book_id = ? and user_id=? and return_date is null";
    String updateIssue = "update issued_books set return_date = ? where book_id = ? and user_id = ? and return_date is null";
    String updateBook = "update books set is_available = true where id = ?";

    try (Connection conn = DatabaseConnection.getConnection()) {
        PreparedStatement pst = conn.prepareStatement(selectDate);
        pst.setInt(1, bookId);
        pst.setInt(2, userId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            java.sql.Date issueDateSql = rs.getDate("issue_date");
            LocalDate issueDate = issueDateSql.toLocalDate();
            LocalDate today = LocalDate.now();

            long daysBorrowed = java.time.temporal.ChronoUnit.DAYS.between(issueDate, today);

            System.out.println("\n--- Return Summary ---");
            System.out.println("Total days kept: " + daysBorrowed);

            if (daysBorrowed > 7) {
                long fine = (daysBorrowed - 7) * 5;
                System.out.println("⚠️ Fine Due: ₹" + fine);
            } else {
                System.out.println("✅ Returned on time. No fine.");
            }
            PreparedStatement pst1 = conn.prepareStatement(updateIssue);
            pst1.setDate(1, java.sql.Date.valueOf(today));
            pst1.setInt(2, bookId);
            pst1.setInt(3, userId);
            pst1.executeUpdate();

            PreparedStatement pst2 = conn.prepareStatement(updateBook);
            pst2.setInt(1, bookId);
            pst2.executeUpdate();

            System.out.println("Book returned Successfully");

        } else {
            System.out.println(">>> Error: No active issuance found for Book ID " + bookId + " and User ID " + userId);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void viewIssuedBooks(){
        String query="select i.id, b.name, u.name, i.issue_date "+
                     "from issued_books i "+
                     "join books b on i.book_id=b.id "+
                     "join users u on i.user_id=u.id "+
                     "where i.return_date is null";

        try(Connection conn=DatabaseConnection.getConnection();
            Statement stm=conn.createStatement();
            ResultSet rs=stm.executeQuery(query)){
                System.out.println("\n========================================================");
                System.out.println("            CURRENTLY BORROWED BOOKS                    ");
                System.out.println("========================================================");
                System.out.printf("%-10s %-20s %-20s %-15s\n", "ID", "Book Title", "User Name", "Issue Date");
                System.out.println("--------------------------------------------------------");
                while(rs.next()){
                   System.out.printf("%-10d %-20s %-20s %-15s\n", 
                   rs.getInt("id"), 
                   rs.getString("name"), 
                   rs.getString("name"), 
                   rs.getDate("issue_date"));
                }
                System.out.println("========================================================");
        }
        catch(Exception e){
            System.out.println("Error fetching issued books "+ e.getMessage());
        }
    }



    public void myBooks(int id){
        String query="select b.id, b.name, i.issue_date from issued_books as i "+
                     "join books b on i.book_id=b.id "+
                     "where i.user_id=? and i.return_date is null";

        try(Connection conn=DatabaseConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(query)){
                pst.setInt(1,id);
                ResultSet rs=pst.executeQuery();
                System.out.println("\n--- Your Active Borrowings ---");
                boolean hasBooks=false;
                System.out.printf("%-25s %-15s\n", "Book Title", "Issued On");
                System.out.println("------------------------------------------");
                while(rs.next()){
                    hasBooks=true;
                    int bookId =rs.getInt("id");
                    String bookName=rs.getString("name");
                    java.sql.Date date =rs.getDate("issue_date");
                    System.out.printf("%-25s %-15s\n", bookName, date);
                }
                if(!hasBooks){
                    System.out.println("You currently have no borrowed books.");
                }
                System.out.println("------------------------------------------");
            }
            catch(Exception e){
                System.out.println("Error fetching your books: " + e.getMessage());
            }
    }
}