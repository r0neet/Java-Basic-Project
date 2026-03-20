
import java.util.Arrays; 

public class arrays {
    public static void main(String[] args) {
        int age = 30;
        int physics = 90;
        int chem = 78;
        int eng = 95;

        int[] marks = new int[3];
        marks [0] = 90;
        marks [1] = 78;
        marks [2] =95;
      //length
        System.out.println(marks.length);

     //sort
     System.out.println(marks[0]);
     Arrays.sort(marks);   // asscending mea sort hogiya 
     System.out.println(marks[0]);

     //2D array
     int[] Marks = {10,15,25};
     int[][] finalMarks = {{10,15,25},{15,15,24}};
     System.out.println(finalMarks[0][2]);
     }
}
