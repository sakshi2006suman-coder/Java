//write a java  program to demonstrate the use of for each loop in java.

import java.util.*;

public class ForEachList {
    public static void main(String[] args) {

        List<String> fruits = Arrays.asList("Apple", "Mango", "Banana");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
