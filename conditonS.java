
import java.util.Scanner;

public class conditonS {
    public static void main(String[] args) {
        //conditional statements 
       // boolean isSunUp = false;
        //if(isSunUp == true)
            //System.out.println("day");
       // else
            //System.out.println("nigth");

        //int age = 3;
       // if (age > 18)
            //System.out.println("can vote");
        //else 
            //System.out.println("can't vote");

       // int a = 0;
       // int b = 40;

       // if (a < 50 && b < 50)    //&& work as a condition that both condition should apply for the output
                                 //|| work as a condition that atleast one condition should apply for the output
            //System.out.println("both less than 50");



         Scanner sc = new Scanner(System.in);
            //pen= 10; notebook= 40

            int cash = sc.nextInt();
            if (cash < 10){
                System.out.println("cannot buy anything");
                System.out.println("get more cash");

            }
            else if( cash > 10 && cash < 50){
                System.out.println("can get 1 thing");

            }
            else {
                System.out.println("can get both");
            }

            //switch
        int day = 2; //1=mon 2=tue...

            switch (day) {
                case 1:
                    System.out.println("monday");
                    break;
                case 2:
                    System.out.println("tuesday");
                    break;
                default:
                    System.out.println("wed-sun");
            }

    }
}
