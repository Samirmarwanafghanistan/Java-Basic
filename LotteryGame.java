
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class LotteryGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int rand1 = rand.nextInt(100);
        
        /*System.out.println(rand1);*/
        System.out.println("Hi! this is the gussing game, write a number to win!!!");
        System.out.print("Enter the lottery (two digit) number: ");
        int gussing = input.nextInt();

        int digitnumber1 = rand1/10;
        int digitnumber2 = rand1%10;

        int gussNumber1 = gussing/10;
        int gussNumber2 = gussing%10;
        
        if(rand1 == gussing){
            System.out.println("Wow! You win 10000$ ");
        } else if (digitnumber1 == gussNumber2 && digitnumber2 == gussNumber1) {
            System.out.println("Oh! you win 3000$");
        } else if (gussNumber1 == digitnumber1 || gussNumber1 == digitnumber2 || digitnumber2 == gussNumber1 || gussNumber2 == digitnumber2) {
            System.out.println("Great! you win 1000$");
        } else {
            System.out.println("Sorry! number is not correct! real number is: " + rand1 );
        }
    }
    
}

