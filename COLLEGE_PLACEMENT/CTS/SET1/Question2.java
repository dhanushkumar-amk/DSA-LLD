package COLLEGE_PLACEMENT.CTS.SET1;

import java.util.Scanner;

public class Question2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int noOfPizza = sc.nextInt();
        int noOfPuffs = sc.nextInt();
        int noOfCoolDrinks = sc.nextInt();

        print(noOfPizza, noOfPuffs, noOfCoolDrinks);
    }

    private static void print(int noOfPizza, int noOfPuffs, int noOfCoolDrinks){
        int pizzaPrice = 100;
        int puffsPrice = 20;
        int coolDrinksPrice = 10;

        int pizzaTotal = noOfPizza * pizzaPrice;
        int puffsTotal = noOfPuffs * puffsPrice;
        int coolDrinksTotal = noOfCoolDrinks * coolDrinksPrice;

        int totalBill = pizzaTotal + puffsTotal + coolDrinksTotal;

        System.out.println("Bill Details : ");

        System.out.println("No of pizzas : " +  noOfPizza);
        System.out.println("No of puffs : " + noOfPuffs);
        System.out.println("No of coolDrinks : " + noOfCoolDrinks);

        System.out.println("Total price : " + totalBill);

        System.out.println("ENJOY THE SHOW!!! ");

    }
}
