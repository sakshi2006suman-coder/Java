//Write a program to demonstrate the use of try-catch block in Java.

public class TryDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 2;
            int c = a / b;

            System.out.println("Result = " + c);
        } catch (Exception e) {
            System.out.println("Exception occurred");
        }

        System.out.println("Program End");
    }
}
