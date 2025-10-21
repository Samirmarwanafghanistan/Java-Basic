
package javabasic;

import java.util.Scanner;

public class ComputingAngleOfTringle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the three corner of tringle: \n");
        System.out.println("Enter the point A: ");
        System.out.print("Enter X1: ");
        double x1 = input.nextDouble();
        System.out.print("Enter Y1: ");
        double y1 = input.nextDouble();
        System.out.println("");
        System.out.println("Enter the point B:");
        System.out.print("Enter X2: ");
        double x2 = input.nextDouble();
        System.out.print("Enter Y2: ");
        double y2 = input.nextDouble();
        System.out.println("");
        System.out.println("Enter the point C:");
        System.out.print("Enter X3: ");
        double x3 = input.nextDouble();
        System.out.print("Enter Y3: ");
        double y3 = input.nextDouble();
        // no we find the lenght between A to B, B to C and A to C
        double AB = Math.sqrt((x2-x1)*(x2-x1)+(y2-y1)*(y2-y1));
        double AC = Math.sqrt((x3-x1)*(x3-x1)+(y3-y1)*(y3-y1));
        double BC = Math.sqrt((x3-x2)*(x2-x2)+(y3-y2)*(y3-y2));
        //now we want to find the real tringle angles, use the cosin law
        double angleA = AB*Math.cos(((AB*AB-BC*BC-AC*AC)/(-2*BC*AC)));
        double angleB = AB*Math.cos(((BC*BC-AB*AB-AC*AC)/(-2*AB*AC)));
        double angleC = AB*Math.cos(((AC*AC-BC*BC-AB*AB)/(-2*AB*BC)));
        System.out.println("The A angle is: "+Math.round(angleA*100)/100.0);
        System.out.println("The B angle is: "+Math.round(angleB*100)/100.0);
        System.out.println("The C angle is: "+Math.round(angleC*100)/100.0);
        
        
        
        
    }
    
}
