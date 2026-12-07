package BasicIo;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the basic salary of a employee:");
        double s=sc.nextDouble();

        System.out.println("Enter the HRA of an employee:");
        double hra=sc.nextDouble();

        System.out.println("Enter the DA of an employee:");
        double da=sc.nextDouble();

        double gross_salary=s+hra+da;
        System.out.println("Total Salary :"+gross_salary);
    }
    
}
