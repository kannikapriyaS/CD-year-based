//Write a Java Program to check whether the first two digits and last two digits of a year are equal.
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int firsttwo =  a/100;
        int lasttwo = a%100;
        if(firsttwo==lasttwo){
            System.out.println("first and last two digits are equal");
        }
        else {
            System.out.println("first and last last two digit are not equal");
        }
    }
    
}