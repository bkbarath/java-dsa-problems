package easy;

public class ArmstrongNumber {

    public static void main(String[] args) {
        System.out.println(isArmstrongNumber(9474));
    }

    public static boolean isArmstrongNumber(int x) {
        if (x < 0) { // return false for negative values
            return false;
        }
        if (x < 10) { // 0 -9 is Armstrong
            return true;
        }
        int digits = String.valueOf(x).length(); // find digit for the input
        int sum = 0;
        int num = x;

        while (num != 0) {// run until 0
            int lastDigit = num % 10; // get last digit

            int power = 1; // initiate power with 1 because of multiplication

//            (int) Math.pow(, digits) // the math power will return double
            for (int i = 0; i < digits; i++) { // manual power by loop
                power *= lastDigit;
            }
            sum += power;
            num /= 10;
        }

        return sum == x;
    }
}
