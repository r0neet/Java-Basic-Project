

class Pen{
    String colour;
    String type; //ballpoint; gel

    public void write(){      //made a function (pen writes)
         System.out.println("write something");
    }
    public void printcolour(){  //made a function for colour
        System.out.println(this.colour);
    }
}
class Student{
    String name;
    int age;

    public void printinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    } 
    Student(){        //non paramiterized constructer. (self made)
       System.out.println("constructer called");
    }
    
   // Student(String name, int age){
        //this.name = name;
        //this.age = age;
   //}
   Student (Student s){
    this.name = s.name;
    this.age = s.age;
   }
}
public class opps {
   public static void main(String[] args) {
       Pen pen1 = new Pen();       // object-1 of class pen
       pen1.colour = "blue";       //properties 
       pen1.type ="gel";           //properties 

       Pen pen2 = new Pen();
       pen2.colour = "black";
       pen2.type = "ballpoint";

       pen1.write();              //called the function to write with the properties assigned
       pen1.printcolour();

       pen2.write();
       pen2.printcolour();

       Student s1 =new Student();    // "Student()" is a constructer (automatic)
       s1.name ="omi";
       s1.age = 23;

       Student s2 = new Student(s1);
       Student s3 = new Student(s2);

       
       //Student s1 = new Student("omi",23);   //this is the way to call para-constru
       s3.printinfo();
   }
}



// when we do one work in many different ways its called polymorphisum