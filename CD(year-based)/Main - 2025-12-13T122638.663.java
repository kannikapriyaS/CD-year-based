//Write a Java Program to check whether two given years have the same last digit.
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int lastdig1 =  a/10;
        int lastdig2 = a%10;
        if(lastdig1==lastdig2){
            System.out.println("both years have the same last digitl");
        }
        else {
            System.out.println("both years does'nt have same last year");
        }
    }
    
}