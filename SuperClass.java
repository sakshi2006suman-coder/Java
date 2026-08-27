////Write a java program to demonstrate the use of super keyword.

public class SuperClass {
    class Animal {
        String color = "White";
    }
    class Dog extends Animal {
        String color = "Black";
        void display() {
            System.out.println("Dog Color: " + color);
            System.out.println("Animal Color: " + super.color);
        }
    }
    public static void main(String[] args) {
        SuperClass sc = new SuperClass();
        Dog d = sc.new Dog();
        d.display();
    }
}