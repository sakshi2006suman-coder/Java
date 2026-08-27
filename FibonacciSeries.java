////Write a java program to print the Fibonacci series up to 10 terms.

public class FibonacciSeries {
    public static void main(String[] args) {
        int first = 0, second = 1;
        System.out.println("Fibonacci Series: " + first+ " " + second);
        for (int i = 1; i < 10; i++) {
            int next = first + second;
            System.out.print(" " + next);
            first = second;
            second = next;
        }  
    }
}
