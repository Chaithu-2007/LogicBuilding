package BasicIo;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the 1st subject marks:");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd subject marks:");
        int b=sc.nextInt();

        System.out.println("Enter the 3rd subject marks:");
        int c=sc.nextInt();

        System.out.println("Enter the 4th subject marks:");
        int d=sc.nextInt();

        System.out.println("Enter the 5th subject marks:");
        int e=sc.nextInt();

        int total=a+b+c+d+e;
         double percentage=(total/500.0)*100;
         System.out.println("Total marks:"+total);
         System.out.println("Percentage:"+percentage + "%");

    }
    
}
