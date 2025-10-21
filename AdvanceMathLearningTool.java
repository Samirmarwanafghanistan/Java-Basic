
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class AdvanceMathLearningTool {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random  rand = new Random();
        int num1 = rand.nextInt(10);
        int num2 = rand.nextInt(10);
        int answer;
        int result1 = num1-num2;
        int result2 = num2-num1;
        if(num1>num2){
            System.out.print("What is the answer for " + num1+ " - "+  num2 +" =? ");
            answer = input.nextInt();
            if((num1-num2) == answer){
                System.out.println("Your answer is correct!");
            }else{
                System.out.println("Your answer isn't correct! real answer is: " +result1);
            }
            
        }
            else if(num2>num1){
            System.out.print("What is the answer for " + num2+ " - "+  num1 +" =? ");
            answer = input.nextInt();
            if((num2-num1) == answer){
                System.out.println("Your answer is correct!");
            }else{
                System.out.println("Your answer isn't correct! real answer is: " + result2);
            }
        }
          
    }
    
}
