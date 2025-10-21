
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class AdvanceLearningToolsSeqentQuestions {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        long startTime = System.currentTimeMillis();
        
        System.out.print("Enter your annswer count: \n");
        int questions = input.nextInt();
        System.out.println("\n");
        int num1;
        int num2;
        int answer;
        int correct=0, incorrect=0;
       
        for(int x = 1; x<=questions; x++){
            num1=rand.nextInt(10);
            num2=rand.nextInt(10);
            System.out.print("What is the result of " + num1  + " + " + num2 + " = ");
            answer = input.nextInt();
            if(num1+num2 == answer){
                System.out.println("Your answer is correct!");
                correct++;
            }else{
                System.out.println("Your answer is incorrect!");
                System.out.println(num1  + " + " + num2 + " should be "+ (num1+num2));
                incorrect++;
            }
            System.out.println(""); 
            long endSecond = System.currentTimeMillis();
            long totalSecond = endSecond-startTime;
            System.out.println("Correct answer is: " + correct + "\n" + " Incorrect answer is: " + incorrect);
            System.out.println("Total time take " + totalSecond);   
            }
        
            
        
           
            
        
        
    }
    
}
