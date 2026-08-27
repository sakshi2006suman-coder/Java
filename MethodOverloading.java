//Write a java program to demonstrate method overloading. 

public class MethodOverloading {
    void show() {
        System.out.println("No parameters");
    }
void show(int a) {
        System.out.println("Integer parameter: " + a);
    }
public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();
        obj.show();
        obj.show(10);
    }

}
