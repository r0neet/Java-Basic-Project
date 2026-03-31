
class Student{
    String name;
    int age;
  // this is called method overloading  (method of same name,age,etc  created in the same class)
    public void printInfo(String name){
        System.out.println(name);
    }
                                           //uses (complile time polymorphisum)as the errors are dedected during compiling 
    public void printInfo(int age){       //all the function has to have diff outcome/ Paramerters 
        System.out.println(age);
    }
 
    public void printInfo(String name, int age){
        System.out.println(name+" "+ age);
    }
}
public class polymorphisum{
   public static void main(String[] args) {
 

       Student s1 =new Student();    // "Student()" is a constructer (automatic)
       s1.name ="omi";
       s1.age = 23;
       
       
       s1.printInfo(s1.age);
   }
}



// when we do one work in many different ways its called polymorphisum