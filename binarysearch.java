//write a java  program for binary search.

import java.util.Scanner;

public class binarysearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int[] a = {10, 20, 30, 40, 50};
        System.out.print("Enter element: ");
        int x = sc.nextInt();
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == x) {
                System.out.println("Element found");
                return;
            }
            if (a[mid] < x)
                low = mid + 1;
            else
                high = mid - 1;
        }

        System.out.println("Element not found");
    }
}

