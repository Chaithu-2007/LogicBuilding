
package Conditional;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the three sides:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if((a>0 && b>0 && c>0 && a+b>c && b+c>a && c+a>b)){
            System.out.println("it is a valid triangle");
        }
        else{
            System.out.println("it is not a valid triangle");
        }
    }
    
}
