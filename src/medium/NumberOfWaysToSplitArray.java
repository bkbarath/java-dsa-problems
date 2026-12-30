package medium;

public class NumberOfWaysToSplitArray {
    public static void main(String[] args) {

//        int[] nums = new int[]{10, 4, -8, 7};
        int[] nums = new int[]{2, 3, 1, 0};
        System.out.println(waysToSplitArray(nums));
    }

    static int waysToSplitArray(int[] nums) {

        int count = 0;
        long totalSum = 0;

        for (int i = 0; i < nums.length; i++) {
            totalSum+=nums[i];
        }

        long leftSum = 0;
        for (int i = 0; i < nums.length-1; i++) {
            leftSum+=nums[i];
            long rightSum = totalSum - leftSum;
            if(leftSum >= rightSum) count++;
        }

        return count;
    }
}
