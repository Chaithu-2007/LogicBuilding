package BasicIo;
import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the bill Amount:");
        double bill=sc.nextDouble();

        System.out.println("Enter the discount percentage:");
        double discount=sc.nextDouble();

        double discountAmount=bill*discount/100;
        double totalbill=bill-discountAmount;

        System.out.println("Bill amount:"+bill);
        System.out.println("Discount percentage:"+discount);
        System.out.println("Total Amount:"+totalbill);
    }
}