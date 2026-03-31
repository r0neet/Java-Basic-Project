
class Shape{            //single lvl inheritence 
    public void area() {
        System.out.println("display area");
    }
}

class Triangle extends Shape{
    public void area(int l, int h){
       System.out.println(1/2*l*h);
    }
}
                        //Multi-lvl inheritence 
class EquilateralTriangle extends Triangle {
    public void area (int l, int h){
        System.out.println(1/2*l*h);
    }
}
                        //Hierarchial lvl inheritence 
                        //both Triangle&Circle extends Shape class   
class Circle extends Shape{
    public void area (int r){
        System.out.println((3.14)*r*r);
    }
}


public class inheritance{
    public static void main(String[] args) {
       Bank.Account acc1 = new Bank.Account();   //here we imported Account class func from Account.java  
       acc1.name = "omi";                        //used it to declaire acc name 
       System.out.println(acc1.name);
    }
}
// more two type of inheritence
// hybrid inheritence - mix of all three above 
// multiple inheritence  (in java it is not use under class its used in interfaces)