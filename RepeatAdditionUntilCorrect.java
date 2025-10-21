
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class RepeatAdditionUntilCorrect {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int num1 = rand.nextInt(10);
        int num2 = rand.nextInt(10);
        int answer;
        while(true){
            System.out.print("What is the result for " + num1 + " + " + num2 + " =? " );
            answer=input.nextInt();
            if((num1+num2) ==answer){
                System.out.println("Your answer is corrcet");
                break;
            }else{
                System.out.println("Try Again!");
            }
            
        }
        
        
        
    }
    
}
