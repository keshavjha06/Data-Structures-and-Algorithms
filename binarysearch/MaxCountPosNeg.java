package binarysearch;

public class MaxCountPosNeg {

    public static void main(String[] args) {
        int[] arr = { -5, -4, -3, -2, -1, 0, 0, 0, 1, 2, 6, 8, 9, 10 };
        System.out.println(maxCountPosNeg(arr));
    }

    static int maxCountPosNeg(int[] arr) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] < 0) {
                low = mid + 1;
            } else if (arr[mid] > 0) {
                high = mid - 1;
            } else {
                return Math.max(mid, arr.length - mid - 1);
            }
        }
        return Math.max(low, arr.length - low);
    }
}
