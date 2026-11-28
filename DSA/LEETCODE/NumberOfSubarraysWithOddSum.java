package DSA.LEETCODE;

public class NumberOfSubarraysWithOddSum {
    static void main(String[] args) {

    }

     public int numOfSubarrays(int[] arr) {
       final int MOD = 1_000_000_007;

        int oddCount = 0;
        int evenCount = 1;   // empty prefix has even sum (0)
        int parity = 0;      // parity of the running prefix sum

        long result = 0;

        for (int num : arr) {
            parity = (parity + num) & 1;   // safe: no overflow

            if (parity == 1) {
                result += evenCount;       // odd - even = odd subarray sum
                oddCount++;
            } else {
                result += oddCount;        // even - odd = odd subarray sum
                evenCount++;
            }
            result %= MOD;                 // keep result small
        }

        return (int) result;
    }
}
