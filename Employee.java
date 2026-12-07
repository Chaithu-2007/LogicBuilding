
import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Monthly salary:");
        double m=sc.nextDouble();

        System.out.println("Ener the total Working days:");
        int twd=sc.nextInt();

        System.out.println("Ener the days attended:");
        int da=sc.nextInt();

        double  ps=(m/twd)*da;

        System.out.println("Total Payable salary:"+ps);

    }
    
}
