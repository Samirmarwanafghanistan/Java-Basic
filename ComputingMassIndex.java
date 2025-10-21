
package javabasic;

import java.util.Scanner;

public class ComputingMassIndex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("This Application work for finding your BMI (Body Mass Index)");
        System.out.print("Please insert your weight: ");
        double weight = input.nextDouble();
        System.out.print("Please insert your Higth: ");
        double hight = input.nextDouble();
        double bmi = weight/hight;
        if(bmi<18.5){
            System.out.println("Underweight");
        } else if (bmi>=18.5 && bmi<25) {
            System.out.println("Normal");
        } else if (bmi>=25 && bmi<30) {
            System.out.println("Overweight");
        } else if (bmi>=30) {
            System.out.println("Obese");
        }
    }
    }
   
