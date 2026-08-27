//Java program to implement constructor and constructor overloading.

class Student {
    String name;
    int age;
    Student() {
        name = "Sakshi";
        age = 20;
    }
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class ConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student();              
        Student s2 = new Student("Chunchun", 21);   
        s1.display();
        s2.display();
    }
}