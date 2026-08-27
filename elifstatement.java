// This program checks if a number is even, divisible by 3, or neither.

public class elifstatement {
    public static void main(String[] args) {
        int n = Integer.parseInt(System.console().readLine("Enter a number: "));
    if (n % 2 == 0) {
        System.out.println(n + " is an even number.");
    } else if (n % 3 == 0) {
        System.out.println(n + " is divisible by 3.");
    } else {
        System.out.println(n + " is neither even nor divisible by 3.");
    }
    }
}