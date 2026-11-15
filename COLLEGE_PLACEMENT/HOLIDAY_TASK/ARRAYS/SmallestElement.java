package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class SmallestElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,56,7};
        System.out.println(smallest(arr));
    }

    private static int smallest(int[] arr){
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            min = Math.min(min, arr[i]);
        }
        return min;
    }
}