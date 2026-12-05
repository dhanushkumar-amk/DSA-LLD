package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class CountPositiveAndNegative {
    static void main(String[] args) {
        int[] arr = {-1,2,3,-4,5,6,7,-8};
        count(arr);
    }

    private static void count(int[] arr){
        int positiveCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0)
                negativeCount++;
            else
                positiveCount++;
        }

        System.out.println("Positive count = " + positiveCount);
        System.out.println("Negative count = " + negativeCount);
    }
}
