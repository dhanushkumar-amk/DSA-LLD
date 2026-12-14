package COLLEGE_PLACEMENT.CTS.SET1;

import java.util.Scanner;

public class Question1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int fuel = sc.nextInt();
        float km = sc.nextFloat();

        calculate(fuel, km);
    }


    private static void calculate(int fuel, float km){
        if (fuel <= 0 || km <= 0){
            System.out.println("Invalid values");
            return;
        }


        final float KM = 0.6214f;
        final float LTR = 0.2642f;

        float indian = ((fuel * 100) / km);

        float usFuel = fuel * LTR;
        float usKm = km * KM;

        float us = usKm / usFuel;


        System.out.printf("The indian output %.2f" , indian);
        System.out.println();
        System.out.printf("The us ouptut %.2f", us);
    }
}
