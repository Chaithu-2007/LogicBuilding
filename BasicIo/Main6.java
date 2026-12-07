package BasicIo;

import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the minutes:");
        int minutes=sc.nextInt();

        int hrs=minutes/60;
        int remaining_minutes=minutes%60;

        System.out.println("Hours:"+hrs);
        System.out.println("remaining_minutes:"+remaining_minutes);
    }
    
}
