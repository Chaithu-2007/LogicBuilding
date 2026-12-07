package BasicIo;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of days:");
        int days=sc.nextInt();

        int years=days/365;
        int remaining_days=days%365;

        int weeks=remaining_days/7;
        int daysleft=remaining_days%7;

        System.out.println("Years:"+years);
        System.out.println("Weeks:"+weeks);
        System.out.println("Daysleft:"+daysleft);
    }
    
}
