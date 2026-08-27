//write a java program to check whether a number id odd  or even.

public class ControlstatementDemo {
    public static void main(String[] args) {
        int number = Integer.parseInt(
            System.console().readLine("Enter a number: ")
        );

        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }
}