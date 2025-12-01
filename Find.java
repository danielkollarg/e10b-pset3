/*
 * This class contains functionality to search through files inputted for a
 * keyword and print all lines that contain the keyword. It contains a main
 * function to take in the keyword and filenames from the command line.
 * 
 * @author Daniel Kollar-Gasiewski
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Find {
    public static void main(String[] args) throws FileNotFoundException {
        int longestFileName = 0;
        
        for (int i = 1; i < args.length; i++) {
           //fileNames.add(args[i]);
            longestFileName = Math.max(longestFileName, args[i].length());
            Scanner fileScanner = new Scanner(new File(args[i]));
            searchFile(args[0], fileScanner, args[i]);
        }
    }

    /*
     * This function searches through the provided file for the keyword and
     * prints the lines out that contain the keyword.
     * 
     * @param String The inputted keyword to search for
     * @param Scanner The file scanner to search through the file
     * @param String The file name of the file being searched through
     */
    private static void searchFile(String keyword, Scanner fileScanner, String fileName) {
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            if (line.contains(keyword)) {
                System.out.printf("%s: %s\n", fileName, line);
            }
        }
    }
}
