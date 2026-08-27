//This program demonstrates exception handling in Java. It attempts to divide a number by zero and catches the resulting ArithmeticException.

public class ExceptionExample {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;

            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        System.out.println("Program continues...");

}
}