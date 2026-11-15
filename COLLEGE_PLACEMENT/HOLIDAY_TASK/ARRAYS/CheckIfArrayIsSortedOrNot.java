package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class CheckIfArrayIsSortedOrNot {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,9,6,7,8};
        System.out.println(isSorted(arr));
    }

    private static boolean isSorted(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1])
                return false;
        }
        return true;
    }
}
