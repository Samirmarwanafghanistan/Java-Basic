
package javabasic;

import java.util.Random;
import java.util.Scanner;

public class GussingnumberGame {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       Random  rand = new Random();
       int gussingNumber = rand.nextInt(100);
       //System.out.println(gussingNumber);
       int userguss;
       System.out.print("Gusse a number between 0 to 100: ");
        
       while(true){
           userguss = input.nextInt();
           if(userguss == gussingNumber){
               System.out.println("Your gussing number is correct!");
               break;
           }
           if(userguss>gussingNumber){
               System.out.print("Try a smaller number: ");
           }
           if(userguss<gussingNumber){
               System.out.print("Try a bigger number: ");
           }
       }
    }
    
}
