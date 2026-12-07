package Conditional;

import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age:");
        int a = sc.nextInt();

        if (a >= 18) {
            System.out.println("You are eligible for driving license.");
        } else {
            System.out.println("You are not eligible for driving license.");
        }

        sc.close();
    }
}