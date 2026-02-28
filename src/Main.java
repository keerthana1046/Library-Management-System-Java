import java.util.*;


public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         UserDAO userdao=new UserDAO();
         while (true) { 
            System.out.println("\n========================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM   ");
            System.out.println("========================================");
            System.out.println("1. Login");
            System.out.println("2. Logout");
            System.out.println("Enter your choice: ");
            int choice=sc.nextInt();

            if(choice==1){
                System.out.print("Enter ID: ");
                int i = sc.nextInt();
                System.out.print("Enter Password: ");
                String pass = sc.next();
                String role=userdao.login(i, pass);
                if(role==null){
                     System.out.println("Invalid ID or Password. Try again...");
                     return;
                    }
                System.out.println("Login Successful! Welcome, " + role);
                if(role.equalsIgnoreCase("admin")){
                   showAdminMenu();
                   }
                else if(role.equalsIgnoreCase("user")){
                   showUserMenu(i);
                   }
            }
            else if(choice==2){
                System.out.println("Logging you out");
                break;
            }
         }
    }
    //user menu
    public static void showUserMenu(int i){
        Scanner sc=new Scanner(System.in);
        BookDAO bookdao=new BookDAO();
        IssueDAO issuedao=new IssueDAO();
         while(true){
            System.out.println("\n========================================");
            System.out.println("   USER MENU   ");
            System.out.println("========================================");
            System.out.println("1. Search by Book title");
            System.out.println("2. View All Books");
            System.out.println("3. View Borrowed Books");
            System.out.println("4. Logout");
            System.out.println("Select category: ");

            int choice=sc.nextInt();
            if(choice==1){
                System.out.println("Enter the Book name: ");
                String str=sc.next();
                bookdao.searchBook(str);
            }
            else if(choice==2){
                bookdao.viewBook();
            }
            else if(choice==3){
                issuedao.myBooks(i);
            }
            else if(choice==4){
                break;
            }

        }

    }


    //admin menu
    public static void showAdminMenu(){

        Scanner sc=new Scanner(System.in);
        BookDAO bookdao=new BookDAO();
        UserDAO userdao=new UserDAO();
        IssueDAO issuedao=new IssueDAO();
        while(true){
            System.out.println("\n========================================");
            System.out.println("   ADMIN MENU  ");
            System.out.println("========================================");
            System.out.println("1. Book Management");
            System.out.println("2. User Management");
            System.out.println("3. Transaction Management");
            System.out.println("4. Exit");
            System.out.println("Select category: ");

            int choice=sc.nextInt();

            if(choice==1){
                System.out.println("\n-----Book Management-----");
                System.out.println("1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Delete");
                System.out.println("4. Exit");
                int bookchoice=sc.nextInt();
                
                if(bookchoice==1){
                System.out.println("Enter Name of the book: ");
                String name=sc.next();
                System.out.println("Enter Author Name: ");
                String author=sc.next();
                bookdao.addBook(name, author);
                }
                else if(bookchoice==2){
                 bookdao.viewBook();
                }
                else if(bookchoice==3){
                System.out.println("Enter the row you want to delete:");
                int row=sc.nextInt();
                bookdao.deleteBook(row);
                }
                else{
                break;
                }
            }
            else if(choice==2){

                boolean userExit=false;
                while(!userExit){
                System.out.println("\n-----User Management-----");
                System.out.println("1. Add User");
                System.out.println("2. View users");
                System.out.println("3. Update User");
                System.out.println("4. Delete user");
                System.out.println("5. Back");
                int userchoice=sc.nextInt();


                if(userchoice==1){
                    System.out.print("Name: "); 
                    String n = sc.next();
                    System.out.print("Email: "); 
                    String e = sc.next();
                    System.out.print("Contact: "); 
                    String c = sc.next();
                    userdao.addUser(new User(0, n, e, c));
                }
                else if(userchoice==2){
                    List<User> users=userdao.viewUsers();
                    for(User u:users){
                        u.displayProfile();
                    }
                }
                else if (userchoice == 3) {
                        System.out.print("Enter User ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String n = sc.nextLine();
                        System.out.print("New Email: ");
                        String e = sc.nextLine();
                        System.out.print("New Contact: ");
                        String c = sc.nextLine();
                        userdao.updateUser(new User(id, n, e, c));
                    }
                    else if (userchoice == 4) {
                        System.out.print("Enter User ID to delete: ");
                        int id = sc.nextInt();
                        userdao.deleteUser(id);
                    }
                    else {
                        userExit = true;
                    }
                }
            }
            else if(choice==3){
                System.out.println("\n-----Transaction Management-----");
                System.out.println("1. Issue Book");
                System.out.println("2. Return Book");
                System.out.println("3. View Issued Books");
                System.out.println("Enter your Choice:");
                int tchoice=sc.nextInt();

                if(tchoice==1){
                    System.out.println("Enter Book ID: ");
                    int bid=sc.nextInt();
                    System.out.println("Enter User ID: ");
                    int uid=sc.nextInt();
                    issuedao.issueBook(bid, uid);
                }
                else if(tchoice==2){
                    System.out.println("Enter the book ID to be returned: ");
                    int bid=sc.nextInt();
                    System.out.println("Eneter the user ID to be returned: ");
                    int uid=sc.nextInt();
                    issuedao.returnBook(bid,uid);
                }
                else if(choice==3){
                    issuedao.viewIssuedBooks();
                }

            }
            else if(choice==4){
                System.out.println("Exiting from the System, GoodBye!");
                break;
            }
        }
    

}
}






    

