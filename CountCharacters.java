//Q2. Write a java program to count the number of characters in a string. The program should prompt the user to enter a string and then display the total number of characters in that string.

import java.util.Scanner;

public class CountCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int count = str.length();

        System.out.println("Number of characters = " + count);
    }
}
