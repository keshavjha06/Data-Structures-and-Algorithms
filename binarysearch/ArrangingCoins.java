package binarysearch;

public class ArrangingCoins {

    public static void main(String[] args) {
        int number = 8;
        System.out.println(arrangeCoins(number));
    }

    static int sqrt(int n) {
        int low = 0, high = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (mid * mid == n)
                return mid;
            else if (mid * mid > n)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return high;

    }

    static int arrangeCoins(int n) {
        return (sqrt(8 * n + 1) - 1) / 2;
    }

}
