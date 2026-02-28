public class User extends Person {
    private String contact;
    public User(int id, String name,String email,String contact){
        super(id,name,email);
        this.contact=contact;
    }

    @Override
    public void displayProfile(){
        System.out.println("ID: " + getId() + 
                       " | Name: " + getName() + 
                       " | Email: " + getEmail() + 
                       " | Contact: " + this.contact);
    }
    public String getContact()
    {
        return contact;
    }
    public void setContact(String contact){
        this.contact=contact;
    }
}
