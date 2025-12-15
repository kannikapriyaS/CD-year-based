//Write a Java Program to check whether a given year and month combination is valid and print the number of days in that month.
import java.util.Scanner;

public class YearMonthDaysIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        if (month < 1 || month > 12 || year <= 0) {
            System.out.println("Invalid year or month combination.");
        } else {
            int days = 0;

            if (month == 1 || month == 3 || month == 5 || month == 7 || 
                month == 8 || month == 10 || month == 12) {
                days = 31;
            } else if (month == 4 || month == 6 || month == 9 || month == 11) {
                days = 30;
            } else if (month == 2) {
                // Check for leap year
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    days = 29;
                } else {
                    days = 28;
                }
            }

            System.out.println("Year: " + year + ", Month: " + month + " has " + days + " days.");
        }

        sc.close();
    }
}
