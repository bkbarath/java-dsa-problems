package easy;

public class SmallestEvenNumber {
    public static void main(String[] args) {
        System.out.println(smallestEvenMultiple(6));
    }

    static int smallestEvenMultiple(int n) {
        int m = 2; // we know m is default 2

        if (n % 2 == 0) return n; // for even number n is the lcm

        return m * n; // for odd numbers
//        return n / gcd(n, m) * m; // this will be the output for when we don't know the m
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int remind = a % b;
            a = b;
            b = remind;
        }

        return a;
    }
}

