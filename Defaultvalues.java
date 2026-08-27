//This program demonstrates the default values of different data types in Java.

public class Defaultvalues {
    int i;
    char c;
    float f;
    byte b;
    short s;
    boolean bool;
    long l;

    public static void main(String[] args) {
        Defaultvalues obj = new Defaultvalues();

        System.out.println("Default value of int: " + obj.i);
        System.out.println("Default value of char: " + obj.c);
        System.out.println("Default value of float: " + obj.f);
        System.out.println("Default value of byte: " + obj.b);
        System.out.println("Default value of short: " + obj.s);
        System.out.println("Default value of boolean: " + obj.bool);
        System.out.println("Default value of long: " + obj.l);
    }
}