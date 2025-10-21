
package javabasic;

import java.util.Scanner;

public class NumberDetecition {
    public static void main(String[] args) {
        Scanner  input = new Scanner(System.in);
        String number = input.next();
        
        
        if(number.startsWith("077") || number.startsWith("076")){
            System.out.println("Number relate to ATOMA");
        }
        else if(number.startsWith("078") || number.startsWith("073")){
            System.out.println("Number is relate to Etisalat");
        }else{
            System.out.println("Invalid number!");
        }
        
        
    }
    
}
