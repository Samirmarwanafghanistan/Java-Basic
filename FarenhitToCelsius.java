
package javabasic;

import java.util.Scanner;

public class FarenhitToCelsius {

    public static void main(String[] args) {
      // this application work to change the temprature grade centigrades to fahrenheit;
      // the formula is this: celsius = (5/9)*(farenheit -32);
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the fahrenheit degree to chnage it to  celsius: ");
        double farenhit = input.nextDouble();
        double celsius = (5.0/9)*(farenhit-32);
        System.out.println("The celsius degree is: " + celsius);
    }
    
}
