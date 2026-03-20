

public class method {
    public static void printJava(){      //this is our method 
        System.out.println("hello world");
    }
    public static void printName(String name){
        System.out.println(name);
    }
    public static void printSum(int a,int b){
        int sum = a+b; 
        System.out.println(sum);
    }
    public static void main(String[] args) {
        //METHODS
        //System.out.println("hello world");
       // System.out.println("hello world");
        //System.out.println("hello world");
        printJava();                //calling the method 
        printJava();
        printJava();
        printName("omi");
        printSum(50, 40);
    }
}
