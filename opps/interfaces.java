interface Animal{
    int eyes = 2;        //public static and final. (same for all)
    public void walk();            // interfaces ke ander constructors nahi ho sakte and can't store non abstract func or any func impimentation 
       // work is only defined here
}
interface Herbivore{

}                           //***Multiple inheriteace jo java mea interface use karke karte hea ****
class Horse implements Animal,Herbivore {         // interfaces ko extend nahi karte hea in java we use implements
   public void walk(){              // we have to implement walk here to get output (implement kiya matlab use kiya )
    System.out.println("walks on four legs");
   }    
} 
public class interfaces {
    public static void main(String[] args) {
        Horse H1 = new Horse();
        H1.walk();
    }
}
// all the fields in interfaces or public static and final by default
// all methods are public and abstract by default
// A class that implements an interface must implement all the methods declared in the interface
// interfaces supports the functionality of multiple inheritance 
