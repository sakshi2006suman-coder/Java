//write a java  program to demonstrate the use of method references in java .

import java.util.*;

public class MethodReferenceExample {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Sakshi", "Ankita", "Riya", "suman");

        System.out.println("Using Lambda Expression:");
        names.forEach(name -> System.out.println(name));

        System.out.println();

        System.out.println("Using Method Reference:");
        names.forEach(System.out::println);
    }
}