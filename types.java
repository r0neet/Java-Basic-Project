
public class types {
    public static void main(String[] args) {
        //byte -1 [-128 to 127]
        //short -2
        //int -4
        //long -8
        //float -4
        //double -8
        //char -2 [a,b,c,d]
        //boolean -1 [t/f]
        
        //Primitive type
        byte age = 30;
        int phone = 1234567890;
        long phone2 = 12345678900L; // we use L at last to tell java that we are storing a long integer 
        float pi = 3.14F; // we use F to say java that its a float integer 
        char letter = '@';
        boolean isAdult = false;

        //Non-Primitive types
        String name ="Apu";
        String friend = new String("akku");  // new is a keyword from dictionary to call out new variables
        System.out.println(name.length());  //length is func to count  '.' is the operater to call 



    
    }
}
