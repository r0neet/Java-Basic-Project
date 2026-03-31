abstract class Animal{        //abstraction is used in the class animal as it has no use 
    abstract void walk();     // same for the method

    Animal() {
        System.out.println("you are creating a new animal");    // a constructor for Class animal
    }                                                              // sabse pehele base class constructer is called in the output then derived class ((constructor chaining))

    public void eats(){
        System.out.println("Animal eats");
    }    
}
class Horse extends Animal{
    Horse(){
        System.out.println("a new Horse is created");    // a constructor for class horse
    }
    public void walk(){
        System.out.println("walk on 4 legs");
        
    }
}

class Chicken extends Animal{
    public void walk(){
        System.out.println("walk on two legs");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        Horse H1 = new Horse();
        H1.walk();
        H1.eats();
    }
}
//some rules for abstraction 
//- an abstract class must be declared with an abstract key word 
//- it can have abstract and non abstract methods 
//- it cannot be instantiated 
//- can have constructor and static methods also 
//- can have final method 