package easy;

public class NumberOfCommonFactors {
    public static void main(String[] args) {
        System.out.println(commonFactors(25, 30));
    }

    static int commonFactors(int a, int b) {

        int factors = 0; // initial factors

        // run the loop until the min value
        for (int i = 1; i <= Math.min(a, b); i++) {
            // check both the values are divisible by i
            if (a % i == 0 && b % i ==0) {
                factors++;
            }
        }

        // return number of factors
        return factors;
    }
}
