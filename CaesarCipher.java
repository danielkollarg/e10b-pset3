/*
 * This class contains functionality to encipher and decipher text from an input
 * file and print the output to a new or existing file. It contains a main
 * function to take in the input from the user and perform the correct operation.
 * 
 * @author Daniel Kollar-Gasiewski
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to CaesarCipher");
        System.out.println();
        int cipher = 0;
        while (cipher != -1) {
            System.out.print("Enter 1 to encipher, or 2 to decipher (-1 to exit): ");
            cipher = keyboard.nextInt();
            if (cipher == -1) {
                continue;
            }

            System.out.print("What shift should I use? ");
            int shift = keyboard.nextInt();

            System.out.print("What is the input file name? ");
            keyboard.nextLine();
            String fileInName = keyboard.nextLine();

            System.out.print("What is the output file name? ");
            String fileOutName = keyboard.nextLine();

            // Read in input file
            Scanner fileInput = new Scanner(new File(fileInName));
            PrintWriter writer = new PrintWriter(new FileWriter(fileOutName));
            while (fileInput.hasNextLine()) {
                // parse through lines
                String inputString = fileInput.nextLine();
                String outputString;
                // perform cipher operation
                if (cipher == 1) {
                    outputString = caesarEncipher(inputString, shift);
                } else {
                    outputString = caesarDecipher(inputString, shift);
                }
                // output line to output file
                writer.println(outputString);
            }
            writer.close();

            System.out.println("DONE!");
            System.out.println();
        }
    }
    
    /*
     * This function enciphers the input string based on the inputtes shift. 
     * 
     * @param String The string inputted to be enciphered
     * @param shift The integer amount to shift the characters by
     * @return String The enciphered version of the inputted string
     */
    public static String caesarEncipher (String input, int shift) {
        if (shift == 0) {
            return input;
        }

        StringBuilder sbOutput = new StringBuilder();

        char [] alphabet = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        int alphabetIndexTotal = alphabet.length - 1;

        // check if letter and uppercase
        for (int i = 0; i < input.length(); i++) {
            char currChar = input.charAt(i);
            if (Character.isLetter(currChar) && Character.isUpperCase(currChar)) {
                // loop through alphabet, find letter, shift and account for wraparound
                for (int r = 0; r < alphabet.length; r++) {
                    if (alphabet[r] == currChar) {
                        if (r + shift > alphabetIndexTotal) { // positive shift
                            int newIndex = r - alphabetIndexTotal + shift - 1;
                            sbOutput.append(alphabet[newIndex]);
                        } else if (r + shift <= 0) { // negative shift
                            int newIndex = alphabetIndexTotal + r + shift + 1;
                            // index = 5
                            // shift = -10
                            // final index = 20
                            sbOutput.append(alphabet[newIndex]);
                        } else {
                            sbOutput.append(alphabet[r + shift]);
                        } 
                    }
                }
            } else {
                sbOutput.append(currChar);
            }
        }
        return sbOutput.toString();
    }

    /*
     * This function deciphers the input string based on the inputtes shift. 
     * 
     * @param String The string inputted to be deciphered
     * @param shift The integer amount to shift the characters by
     * @return String The deciphered version of the inputted string
     */
    public static String caesarDecipher (String input, int shift) {
        // same as encipher but change shift direction
        return caesarEncipher(input, shift * -1);
    }

}
