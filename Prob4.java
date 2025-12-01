// Daniel Kollar-Gasiewski

import java.util.InputMismatchException;
import java.util.Scanner;

public class Prob4 {
    public static void main(String[] args) {
        boolean notComplete = true;
        while (notComplete) {
            Scanner keyboard = new Scanner (System.in);
            int n1, n2;
            try {   
                System.out.print("Type and int: ");
                n1 = keyboard.nextInt();
                System.out.print("Now type another int: ");
                n2 = keyboard.nextInt();
                int r = n1 / n2;
                notComplete = false;
            } catch (ArithmeticException e) {
                System.out.println("Unable to divide by 0, please try again");
            } catch (InputMismatchException e) {
                System.out.println("User did not input a number, please try again.");
            }
        }
        
    }
}
