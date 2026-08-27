////Write a java program to demonstrate the use of static variable.

public class StaticDemo {
    // Static variable
    static int count = 0;
    // Constructor


    public static void main(String[] args) {

        // Accessing static variable using class name
        System.out.println("Number of objects created: " + StaticDemo.count);
    }
}