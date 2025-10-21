
package javabasic;

public class CurrentTime {
    public static void main(String[] args) {
        // This application work to find current time o kabul;
        // we use miliseconds method in java;
        long miliseond = System.currentTimeMillis();
        long total_second = miliseond/1000;
        long current_second = total_second%60;
        // we use 60 + (30) for kabul zone, the kabul zone time is: (Wolrd Time + 4.30)
        long total_minute = total_second/60 + 30;
        long current_minute = total_minute%60;
        // here 60 + (4) is for kabul  zone;
        long total_hours = total_minute/60 + 4;
        long current_hour = total_hours%12;
        System.out.println("Current time in Kabul: " + current_hour + ":" + current_minute + ":" + current_second);
        
    }
    
}
