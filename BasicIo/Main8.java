package BasicIo;

import java.util.Scanner;



public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter thye first number:");
        int a=sc.nextInt();

        System.out.println("Enter the second number:");
        int b=sc.nextInt();

        int rem=a%b;

        System.out.println("Reminder:"+rem);

    }
    
}
