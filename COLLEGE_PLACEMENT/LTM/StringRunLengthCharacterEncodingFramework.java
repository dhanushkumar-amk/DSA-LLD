package COLLEGE_PLACEMENT.LTM;

public class StringRunLengthCharacterEncodingFramework {

    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, 9};
        int k = 15;

        System.out.println(maximumLength(arr, k));
    }

    private static int maximumLength(int[] arr, int k) {
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum <= k) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }

        return max;
    }
}