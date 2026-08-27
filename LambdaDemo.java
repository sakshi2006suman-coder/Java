// Java program to demonstrate the use of Lambda Expressions

interface Hello {
    void show();
}
public class LambdaDemo {
    public static void main(String[] args) {
        Hello h = () -> System.out.println("Hello, Java Lambda!");
        h.show();
    }
}
