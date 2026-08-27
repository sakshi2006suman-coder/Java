////Write a java program to demonstrate the use of if statement. The program should check if a person is eligible to vote based on their age. 

import java.util.Scanner;

public class ifstatement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            
            if (age >= 18) {
                System.out.println("You are eligible to vote.");
            } else {
                System.out.println("You are not eligible to vote.");
            }
        }
    }
}