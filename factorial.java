//write a java program to  find a factorial of a number using loop.

public class factorial {
    int num = 5;

    public static void main(String[] args) {
        factorial obj = new factorial();

        int fact = 1;

        for (int i = 1; i <= obj.num; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + obj.num + " is: " + fact);
    }
}