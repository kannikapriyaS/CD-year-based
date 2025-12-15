//Write a Java Program to check whether a year is a leap year or not.
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a%100==0 || a%400==0 || a%4==0){
            System.out.println("its leap year");
        }
        else{
            System.out.println("its not a leap year");
        }
    }
    
}