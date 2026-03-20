public class expectionH {
    public static void main(String[] args) {
        // TRY - CATCH in EXCEPTION HANDLING
        int[] marks = {97,98,95};
        try {    //inside this we write what we think can cause error
            System.out.println(marks[5]);
        } catch (Exception exception) {   //inside this we write what to do for exception
            //do somithing
        }
        System.out.println("the name is Aman");
    }
}
