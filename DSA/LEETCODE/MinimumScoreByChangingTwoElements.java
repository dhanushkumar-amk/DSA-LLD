package DSA.LEETCODE;

import java.util.Arrays;

public class MinimumScoreByChangingTwoElements {
     public int minimizeSum(int[] nums) {
         Arrays.sort(nums);
         int n = nums.length;

         int option1 = nums[n - 3] - nums[0];
         int option2 = nums[n - 2] - nums[1];
         int option3 = nums[n - 1] - nums[2];

         return Math.min(option1, Math.min(option2, option3));
    }
}
