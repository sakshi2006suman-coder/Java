////Write a java program to demonstrate the use of switch statement.

public class Switch {
    int Day=3;
    public static void main(String[] args) {
        Switch obj=new Switch();
        switch(obj.Day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
        }
    }
}