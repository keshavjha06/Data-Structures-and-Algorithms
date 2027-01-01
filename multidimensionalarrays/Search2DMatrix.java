package multidimensionalarrays;

public class Search2DMatrix {
    public static void main(String[] args) {
        int[][] arr = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        int target = 3;
        Search2DMatrix obj = new Search2DMatrix();
        System.out.println(obj.searchMatrix(arr, target));
    }

    public boolean searchMatrix(int[][] arr, int target) {
        int m = arr.length, n = arr[0].length;
        int i = 0, j = n - 1;
        while (i < m && j >= 0) {
            if (arr[i][j] > target)
                j--;
            else if (arr[i][j] < target)
                i++;
            else
                return true;
        }
        return false;
    }
    
}
