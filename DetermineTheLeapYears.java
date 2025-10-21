
package javabasic;

import java.util.Scanner;

public class DetermineTheLeapYears {
    public static void main(String[] args) {
        Scanner input = new   Scanner(System.in);
        System.out.print("Enter a year to see wether it's leap or not: ");
        int year = input.nextInt();
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
            System.out.println(year+" year is leap!");
        }else{
            System.out.println(year+ " isn't leap year!");
        }
    }
    
}
