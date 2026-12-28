package medium;

public class NumberOfSubarraysWithLCMEqualsToK {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 6, 2, 7, 1};
        int k = 6;
        System.out.println(subarrayLCM(nums, k));
    }

    static int subarrayLCM(int[] nums, int k) {
        int count = 0; // initiate the count

        for (int i = 0; i < nums.length; i++) {
          int lcm = 1;
            for (int j = i; j < nums.length; j++) {
                lcm = lcm / gcd(lcm, nums[j]) * nums[j];
                if (lcm == k) count++;
                if (lcm > k || k % lcm !=0) break;
            }
        }

        return count;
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
