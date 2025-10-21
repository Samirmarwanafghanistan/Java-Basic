
package javabasic;

import java.util.Scanner;

public class ComputingTaxes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please insert your maritual status: ");
        String status = input.nextLine();
        System.out.print("Please insert your salary amount: ");
        double salary = input.nextDouble();

        if((status).equals("Single")){
            if (salary<=8000) {
                System.out.println("No tax for you!");
             } else if (salary<=15000) {
                System.out.println("Your tax is: " + salary/10);
            } else if (salary<=30000) {
                System.out.println("Your tax is: " + salary/15);
            } else if (salary<=50000) {
                System.out.println("Your tax is: " + salary/25);
            } else if (salary<=75000) {
                System.out.println("Your tax is: " + salary/28);
            } else if (salary<=100000) {
                System.out.println("Your tax is: " + salary/33);
            } else if (salary<=150000) {
                System.out.println("Your tax is: " + salary/37);
            }else {
                System.out.println("No tax");
            }
        } else if ((status).equals("Head of Household")) {
            if (salary<=20000) {
                System.out.println("No tax for you!");
            } else if (salary<=38000) {
                System.out.println("Your tax is: " + salary/10);
            } else if (salary<=50000) {
                System.out.println("Your tax is: " + salary/15);
            } else if (salary<=76000) {
                System.out.println("Your tax is: " + salary/25);
            } else if (salary<=100000) {
                System.out.println("Your tax is: " + salary/28);
            } else if (salary<=140000) {
                System.out.println("Your tax is: " + salary/33);
            } else if (salary<=220000) {
                System.out.println("Your tax is: " + salary/37);
            } else {
                System.out.println("No tax");
            }
        } else if ((status).equals("Married")) {
            if (salary<=15000) {
                System.out.println("No tax for you!");
            } else if (salary<=25000) {
                System.out.println("Your tax is: " + salary/10);
            } else if (salary<=45000) {
                System.out.println("Your tax is: " + salary/15);
            } else if (salary<=65000) {
                System.out.println("Your tax is: " + salary/25);
            } else if (salary<=95000) {
                System.out.println("Your tax is: " + salary/28);
            } else if (salary<=120000) {
                System.out.println("Your tax is: " + salary/33);
            } else if (salary<=195000) {
                System.out.println("Your tax is: " + salary/37);
            }else {
                System.out.println("No tax");
            }
        }else {
            System.out.println("Invalid maritual status!");
        }

    }
    
    }
