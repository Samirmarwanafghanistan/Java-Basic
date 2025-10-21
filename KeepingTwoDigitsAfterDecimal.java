
package javabasic;

import java.util.Scanner;

public class KeepingTwoDigitsAfterDecimal {
    public static void main(String[] args) {
        //For doing this project we use the method (Printf) ---> ((%.4f), decimalnumber)
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a dicimal number: ");
        double number = input.nextDouble();
        System.out.printf("Decimal number with two deciaml digits: %.2f\n", number);
    }
    
}
