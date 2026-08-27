//Write a java program to demonstrate the use of do-while loop. The program should print the numbers from 1 to 10 using a do-while loop.

public class DowhileLoop {
    public static void main(String[] args) {
        int i = 2;

        do {
            System.out.println("Count: " + i);
            i++;
        } while (i <= 10);
    }
}