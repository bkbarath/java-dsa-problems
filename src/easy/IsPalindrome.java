package easy;

public class IsPalindrome {

    public static void main(String[] args) {
        int x = 12321;
        System.out.println(isPalindrome(x));
        System.out.println(isPalindromeByHalving(x));
    }
  // is palindrome function
  public static boolean isPalindrome(int x) {
        int reversed = 0; // store the reversed values
        int num = x; // store main value and used to loop

        // return false if the value is in negative 
        if(x < 0) {
            return false;
        }

        // run the loop until the num become 0
        while(num > 0) {
          // find the last digit
            int digit = num % 10;
          // store in the reversed variable
            reversed = reversed * 10 + digit;
          // remove the last digit
            num /= 10;
        }

    // return if the original value and reversed values are same ? true: false
        return reversed == x;
    }

    // function to find the number is palindrome using halving
    public static boolean isPalindromeByHalving(int x) {
        // return false for x less than 0, last digit is 0
        if (x < 0 || (x % 10 == 0 && x != 0))
            return false;

        int half = 0; // to store the half values

        while (x > half) { // run this loop until the half value is less than x
            half = half * 10 + x % 10; // add last digit in reversed
            x /= 10; // removing last digit
        }

        return x == half || x == half / 10; // 1. for even digits, 2. for odd digits

        // 1221 => half = 0, x = 1221 => half = 1, x = 122 => half = 12, x = 12  ==> x == half = true;
        // 12321 => half = 0, x = 12321 => half = 1, x = 1231 => half = 12, x = 123 => half = 123, x = 12
        // x == half = false because having middle digit in half
        // x == half (12 == 123) => x == half / 10 => 12 == 12 (123/ 10 =12)
    }
}
