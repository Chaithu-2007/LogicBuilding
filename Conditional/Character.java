package Conditional;
import java.util.Scanner;

public class Character {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the character or digit or special character");
        char a = sc.next().charAt(0);
        
        if(a>='A'&& a<'Z'){
            System.out.println("it is an upper case letter");
        }
        else if(a>='a' && a<'z'){
            System.out.println("it is an lower case letter");
        }
        else if(a>=0 && a<9){
            System.out.println("it is a digit");
        }
        else{
            System.out.println("it is a special character");
        }
    }
    
}
