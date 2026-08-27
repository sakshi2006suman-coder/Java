////Write a java program to demonstrate the use of lambda expression.

interface Add {
    int sum(int a, int b);
}

public class LambdaAddition {
    public static void main(String[] args) {

        Add add = (a, b) -> a + b;

        System.out.println("Sum = " + add.sum(10, 20));
    }
}    