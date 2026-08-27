 //Write a java program to create a thread by extending the Thread class.

class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        MyThread t = new MyThread(); 
        t.start();                   
    }
}
