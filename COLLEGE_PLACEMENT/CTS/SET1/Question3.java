package COLLEGE_PLACEMENT.CTS.SET1;

import java.util.Scanner;

public class Question3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[4];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        print(arr);

        sc.close();
    }

    private static void print(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            char ch = (char) arr[i];

            System.out.println(arr[i] + "-" + ch);
        }
    }
}