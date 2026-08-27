//Java program to implement multi- level Inheritance

class Person {
    public void speak() { System.out.println("Person speaks."); }
}
class EmployeePerson extends Person {
    public void work() { System.out.println("Employee works at office."); }
}
class Manager extends EmployeePerson {
    public void manage() { System.out.println("Manager manages projects and teams."); }
}
public class MultiLevelInheritance {
    public static void main(String[] args) {
        System.out.println("=== Multi-Level Inheritance ===");
        Manager mgr = new Manager();
        mgr.speak();  // From Person
        mgr.work();   // From EmployeePerson
        mgr.manage(); // From Manager
    }
}