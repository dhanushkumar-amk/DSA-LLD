package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class SumOfArrayElements {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        System.out.println(sum(arr));
    }

    private static int sum(int[] arr){
        int sum = 0;
        for(int num : arr)
            sum += num;

        return sum;
    }
}
