////Write a java program to implement linear search algorithm.

import java.util.Scanner;
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = {10, 20, 30, 40, 50};

        System.out.print("Enter element: ");
        int x = sc.nextInt();

        for (int i = 0; i < a.length; i++) {
            if (a[i] == x) {
                System.out.println("Element found at position " + (i));
                return;
            }
        }

        System.out.println("Element not found");
    }

