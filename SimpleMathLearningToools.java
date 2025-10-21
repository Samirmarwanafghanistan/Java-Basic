
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class SimpleMathLearningToools {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int num1 = rand.nextInt(10);
        int num2 = rand.nextInt(10);
        int result= num1+num2;
        System.out.print("Enter the result for "+  num1 + " + " + num2 + " =? ");
        int answer = input.nextInt();
        if((num1+num2) == answer){
            System.out.println("Your answer is correct;");
        }else{
            System.out.println("Your answer is incorrect the real answer is: " + result);
        }
        
        
    }
    
}
