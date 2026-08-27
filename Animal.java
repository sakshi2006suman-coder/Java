//write a java program for abstract class.

abstract class Animal {
    static class Dog extends Animal{
        void sound(){
            System.out.println("wolf");

        }
    }    
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
