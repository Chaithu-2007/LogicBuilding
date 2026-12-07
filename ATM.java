
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the Account balance :");
        double b=sc.nextDouble();

        System.out.println("Enter the withdrawal amount:");
        double w=sc.nextDouble();

        if(w>b){
            System.out.println("Enter a valid withdrawal amount");
        }
        else if(w<=0)  {
            System.out.println("Invalid amount");
            
        }
        else if((b-w)<1000){
            System.out.println("Maintain atleast 1000 rs in the account");
        }
        else{
            b=b-w;
            System.out.println("Withdrawal successful...");
        }
        System.out.println("remaining balance:"+b);

    }
    
}
