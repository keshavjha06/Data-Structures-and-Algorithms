package multidimensionalarrays;

public class ForEachLoop {
    public static void main(String[] args) {
        int[][] arr = { { 2, 8, 3 }, { 5, 5, 6 }, { 2, 8, 9 } };
        System.out.println("Array elements using for-each loop:");
        for (int[] row : arr) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
    
}
