package recursions;

public class NaturalNumbers {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(sum(n));
    }

    static int sum(int n) {
        if (n == 1)
            return 1;
        int partialAns = sum(n - 1);
        return n + partialAns;
    }
}
