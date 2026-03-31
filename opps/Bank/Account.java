package Bank;

class bank{
    public String owner;
    protected String email; // these are not public / can't be used in other files 
    private String password;   // these are completely private and can be accessed only by getters & setters 

    //getters & setter ()
    public String getPassword(){
        return this.password;
    }
    public void setPassword(String pass){
        this.password = pass;
    }
}                                                                 
public class Account{
    public String name;
    public static void main(String[] args) {
        bank ACC1 = new bank();
        ACC1.owner = "Roneet Bala";
        ACC1.email = "asd@gmail.com";    //protected acces modifier can be used here 
        ACC1.setPassword("abcd");
        System.out.println(ACC1.getPassword());
           
    }
}
