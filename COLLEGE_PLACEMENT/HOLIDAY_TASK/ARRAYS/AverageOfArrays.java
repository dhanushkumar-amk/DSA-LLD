package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class AverageOfArrays {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        System.out.println(average(arr));
    }

    private static int average(int[] arr){
        return  sum(arr) / arr.length;
    }

    private static int sum(int[] arr){
        int sum = 0;
        for(int num : arr)
            sum += num;

        return sum;
    }
}
