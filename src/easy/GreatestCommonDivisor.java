package easy;

public class GreatestCommonDivisor {

    public static void main(String[] args) {
//        int[] a = {12, 18, 24, 30};
//        int[] a = {15, 7, 12, 9};
        int[] a = {8, 8, 8};
        System.out.println(findGcd(a));

    }

    static int findGcd(int[] nums) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int x: nums) {
            max = Math.max(max, x);
            min = Math.min(min, x);
        }

        return gcd(min, max);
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
