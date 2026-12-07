

import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        double s=0;
        for(int i=0;i<=5;i++){

            System.out.println("Enter the product Price:" +i+":");
            Double p=sc.nextDouble();

            System.out.println("Enter the quantity of the product:" +i+":");
            int q=sc.nextInt();

            s+=p*q;

        }

        double g=s*0.18;
        double d=0;
        if(s>3000){
           d=s*0.05;
        }
         double f=s*g-d;
        System.out.println("BILL DETAILS..........");
        System.out.println("Subtotal:"+s);
        System.out.println("GST:"+g);
        System.out.println("Discount:"+d);
        System.out.println("Final Bill:"+f);
    }
    
}
