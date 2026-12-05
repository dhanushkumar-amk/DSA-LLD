package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class CountOddAndEven {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        count(arr);
    }

    private static void count(int[] arr){
        int oddCount = 0;
        int evenCount = 0;

        for(int num : arr){
            if (num % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }

        System.out.println("Even count " + evenCount);
        System.out.println("Odd count " + oddCount);

    }
}
