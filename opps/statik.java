class Student{
    String name;
    static String school;

    public static void changeSchool(){          //static function
        school = "newschool";
    }
}
public class statik{
       public static void main(String[] args) {
           Student.school = "MGIS";     //as school was declared static in class it can direactly hold value
           Student S1 = new Student();
           S1.name = "Tanmay";  
           System.out.println(S1.school);

       }
}
//static hum un chizo ko banate hea jo hum chate hea ki common rahe 