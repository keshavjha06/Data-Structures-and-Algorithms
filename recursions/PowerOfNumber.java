package recursions;

public class PowerOfNumber {
    public static void main(String[] args) {
        int x = 2;
        int n = 3;
        System.out.println(pow(x, n));
    }

    static long pow(int x, int n) {
        if (n == 0)
            return 1;
        long partialAns = pow(x, n - 1);
        return x * partialAns;

    }

   /*  static long pow(int x, int n) {
        if (n == 0)
            return 1;
        long temp = pow(x, n / 2);
        if (n % 2 == 1)
            return temp * temp * x;
        return temp * temp;
    } */

}
