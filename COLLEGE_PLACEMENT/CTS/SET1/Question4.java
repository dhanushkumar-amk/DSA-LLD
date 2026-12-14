package COLLEGE_PLACEMENT.CTS.SET1;

import java.util.Scanner;

public class Question4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int CSECount = sc.nextInt();
        int ECECount = sc.nextInt();
        int MECHCount = sc.nextInt();

        best(CSECount, ECECount, MECHCount);

    }

    private static void best(int CSECount, int ECECount, int MECHCount){
        if (CSECount <= 0 || ECECount <= 0 || MECHCount <= 0){
            System.out.println("Invalid input..");
            return;
        }


        if (CSECount == ECECount && ECECount == MECHCount){
            System.out.println("None of the department has got the highest placement");
            return;
        }

        if (CSECount >= ECECount && CSECount >= MECHCount){
            System.out.println("CSE");
        } else if (ECECount >= MECHCount) {
            System.out.println("ECE");
        }else{
            System.out.println("MECH");
        }

    }


}
