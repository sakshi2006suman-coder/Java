////Write a java program to create an array of strings and print the elements of the array using a for loop.

class StringArray {
    public static void main(String[] args) {
        String[] names = {"Sakshi", "Ragini", "sonam", "Priya", "Neha"};

        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }
}