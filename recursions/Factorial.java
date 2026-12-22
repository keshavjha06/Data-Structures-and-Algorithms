package recursions;

public class Factorial {
    public static void main(String[] args) {
        int n = 5;
        if (n < 0) {
            System.out.println("Error");
        } else {
            System.out.println(factorial(n));
        }

    }

    static int factorial(int n) {
        if (n == 0)
            return 1;
        int partialAns = factorial(n - 1);
        return n * partialAns;
        // or return n * factorial(n - 1);

    }

}
