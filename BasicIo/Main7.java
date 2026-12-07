package BasicIo;

import java.util.Scanner;

public class Main7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the quantity of a product:");
        int q=sc.nextInt();

        System.out.println("Enter the unit price of a prouct:");
        int u=sc.nextInt();

        int productprice=q*u;

        System.out.println("Total Price  of the Product:"+productprice);
    }
    
}
