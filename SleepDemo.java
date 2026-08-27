// Java program to demonstrate the use of Thread.sleep() method

public class SleepDemo {
    public static void main(String[] args) {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
                Thread.sleep(1000); // Pause for 1 second
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}
