package medium;

import java.util.Arrays;

public class TwoSumInputArrayIsSorted {

    public static void main(String[] args) {
//        int[]numbers = {2,7,11,15};
//        int[]numbers = {2,3,4};
        int[]numbers = {-1,0};
        int target = -1;
        System.out.println(Arrays.toString(twoSum(numbers, target)));
    }

    static int[] twoSum(int[] numbers, int target) {

        int left = 0; // left pointer
        int right = numbers.length - 1; // right pointer
        int[] twoSum = new int[2]; // return two sum

        // run till right less than left
        while (left < right) {
            int sum = numbers[left] + numbers[right]; // sum the pointers

            // check the sum with target
            if (sum == target) { // if then update the return array with +1, because that was 1 indexed question
                twoSum[0] = left + 1;
                twoSum[1] = right + 1;
                break;
            }

            // if sum less than target move left pointer to right since it was sorted array
            if (sum < target) {
                left++;
            } else { // else move right pointer to left
                right--;
            }
        }

        return twoSum; // finally return the twosum array
    }
}
