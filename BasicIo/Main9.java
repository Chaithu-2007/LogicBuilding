package BasicIo;

import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the GST:");
        double gst=sc.nextDouble();

        System.out.println("Enter the product price:");
        double p=sc.nextDouble();

        double finalamount=gst+p;

        System.out.println("total price:"+finalamount);
    }
}
