package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class FrequencyElement {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8, 7, 9, 7};
        System.out.println(freq(arr, 7));
    }

    private static int freq(int[] arr, int target){
        int count = 0;
        for(int num : arr){
            if(num == target)
                count++;
        }
        return count;
    }
}
