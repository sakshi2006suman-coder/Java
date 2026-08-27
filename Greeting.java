////Write a java program to Print a greeting message using a method. The program should have a method that prints "Hello, Welcome to the Java Workshop!" and call that method from the main method.

public class Greeting {
    public void sayHello() {
        System.out.println("Hello, Welcome to the Java Workshop!");
    }

    public static void main(String[] args) {
        Greeting greeting = new Greeting();
        greeting.sayHello();
    }
}

