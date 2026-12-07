package BasicIo;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the side of a square:");
        int s=sc.nextInt();

        int perimeter=4*s;
        System.out.println("Perimeter of a square:"+perimeter);
    }
    
}
