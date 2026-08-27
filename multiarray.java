////Write a java program to demonstrate the use of multi-dimensional arrays.

class MultiArray {
    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        // Accessing individual elements
        System.out.println(arr[0][0]); // 10
        System.out.println(arr[1][2]); // 60
        System.out.println(arr[2][1]); // 80
    }
}
