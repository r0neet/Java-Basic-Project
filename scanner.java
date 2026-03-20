import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        //how to take input 
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your name: ");
        int age  = sc.nextInt();  //scanner ka function .nextInt that takes the input 
        System.out.println(age);

    }
}
//sc.next();    will take only word (token)
//sc.nextline(); "      "  sentences