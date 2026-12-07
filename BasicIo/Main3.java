package BasicIo;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the side of a square:");
        int s=sc.nextInt();
        int volume=s*s*s;

        System.out.println("Volume of a square:"+volume);
    }
    
}
