package multidimensionalarrays;

public class Sum {
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                sum = sum + arr[i][j];
            }
        }
        System.out.println("Sum of all elements in the array: " + sum);
    }
    
}
