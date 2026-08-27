//Write a Java program to demonstrate multiple catch blocks.

public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};

            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException

            int x = 10 / 0; // ArithmeticException
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception");
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        catch (Exception e) {
            System.out.println("General Exception");
        }

        System.out.println("Program continues...");
    }
}
