package COLLEGE_PLACEMENT.HOLIDAY_TASK;

public class LTMPractice1 {
    static void main(String[] args) {
        int[] earn = {2,10,3,8,4};
        int[] cost = {5,4,7,3,9};

        System.out.println(minimum(5, earn, cost));
    }


    private static int minimum(int n, int[] earn, int[] cost){
        int earningTotal = 0;
        int costTotal = 0;

        for (int i = 0; i < n; i++) {
            earningTotal += earn[i];
            costTotal += cost[i];
        }

       if (earningTotal >= costTotal)
           return 0;

       return Math.abs(earningTotal - costTotal);
    }
}
