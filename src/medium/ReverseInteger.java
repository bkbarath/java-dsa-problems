package medium;

public class ReverseInteger {
    public static void main(String[] args) {
        System.out.println(reverse(21474836));
    }

    // function to reverse the digit
    public static int reverse(int x) {
        int reverse = 0; // initiate the reversed digit

        while (x != 0) { // loop will run for negative also until its become 0
            int lastDigit = x % 10; // getting last digit
            x /= 10; // remove last digit

            if (reverse > Integer.MAX_VALUE / 10 || reverse < Integer.MIN_VALUE / 10) // check the condition is the int is not in the integer limit
                return 0;

            reverse = reverse * 10 + lastDigit; // add the last digit into the reverse variable
        }

        return reverse;
    }
}
