package COLLEGE_PLACEMENT.HOLIDAY_TASK.ARRAYS;

public class FirstAndLastElement {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        firstLast(arr);

    }

    private static void firstLast(int[] arr){
        System.out.println("First element = " + arr[0]);
        System.out.println("Last element = " + arr[arr.length - 1]);
    }
}
