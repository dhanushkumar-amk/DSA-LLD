package DSA.LEETCODE;

public class SingleNumber3 {
    public int[] singleNumber(int[] nums) {

        int xor = 0;

        for (int num : nums) {
            xor ^= num;
        }

        // Find the rightmost set bit
        int rightmost = xor & -xor;

        // Create two buckets
        int bucket1 = 0;
        int bucket2 = 0;

        for (int num : nums) {

            if ((num & rightmost) == 0) {
                bucket1 ^= num;
            } else {
                bucket2 ^= num;
            }
        }

        return new int[]{bucket1, bucket2};
    }
}