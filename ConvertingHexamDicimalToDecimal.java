
package javabasic;

import java.util.Scanner;

public class ConvertingHexamDicimalToDecimal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the hexadecimal number to change it to decmal: ");
        String hexa = input.nextLine();
        if(hexa.length() != 1){
             System.out.println("You must enter a value!");
             System.exit(0);
        }
        char ch = Character.toUpperCase(hexa.charAt(0));
        if(ch>='A' && ch<='F'){
            int value = ch - 'A'+10;
            System.out.println("The decimal value of " + hexa + " is " + value);
        }
        else if(Character.isDigit(ch)){
            System.out.println("The decimal value of " +ch+ " is " + ch);
        }else{
            System.out.println("Invalid number!");
        }
        
        
    }
    
}
