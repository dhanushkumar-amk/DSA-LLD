package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class CountZeros {
    static void main(String[] args) {
        int[] arr = {1,0,2,0,2,0,0,4,0,0};
        System.out.println(countZero(arr));
    }

    private static int countZero(int[] arr){
        int count = 0;
        for(int num : arr){
            if (num == 0)
                count++;
        }
        return count;
    }
}
