
import java.util.Scanner;

public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int myNumber =(int)(Math.random()*100);
        int userNumber = 0;
        do{
            System.out.println("guess my number(1-100)");
            userNumber = sc.nextInt();

            if (userNumber == myNumber){
                System.out.println("WOOHOO..CORRECT NUMBER!!!");
                break;
            }
            else if (userNumber > myNumber){
                System.out.println("your number is large ");
            }
            else {
                System.out.println("your number is small");
            }
        }  while (userNumber >= 0);
        System.out.println("My number was ");
        System.out.println(myNumber);
    }
    //MINI PROJECT
}
