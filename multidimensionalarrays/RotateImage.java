package multidimensionalarrays;

public class RotateImage {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        rotateImage(arr);
    }

    // Transpose
    static void rotateImage(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix.length; j++) {
                // swap matrix[i][j] with matrix [j][i]
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        // Reverse Each row
        for (int i = 0; i < matrix.length; i++) {
            int stCol = 0 , endCol = matrix[0].length - 1;
            while(stCol < endCol){
                int temp = matrix[i][stCol];
                matrix[i][stCol] = matrix[i][endCol];
                matrix[i][endCol] = temp;
                stCol++;
                endCol--;
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
