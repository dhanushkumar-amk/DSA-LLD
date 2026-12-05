package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class SecondLargest {
    static void main(String[] args) {
          int[] arr = {1,2,3,4,56,7};
        System.out.println(secondLargest(arr));
    }

    private static int secondLargest(int [] arr){
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > first){
                second = first;
                first = arr[i];
            }
            else if (arr[i] > second){
                second = arr[i];
            }
        }
        return second;
    }
}
