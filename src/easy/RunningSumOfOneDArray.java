package easy;

import java.util.Arrays;

public class RunningSumOfOneDArray {

    public static void main(String[] args) {
//        int[] nums = new int[]{1, 2, 3, 4};
//        int[] nums = new int[]{1, 1, 1, 1, 1};
        int[] nums = new int[]{3, 1, 2, 10, 1};
        System.out.println(Arrays.toString(runningSum(nums)));
    }

    static int[] runningSum(int[] nums) {

        // start the array from first index
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + nums[i]; // update the current index with adding previous value
        }
        return nums; // return updated nums
    }
}
