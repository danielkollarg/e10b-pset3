/*
 * This class contains functionality to analyze students answers to an exam.
 * It contains a main method to take in the correct exam answers and the
 * student answers to the exam questions.
 * 
 * @author Daniel Kollar-Gasiewski
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ExamAnalysis {
    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("I hope you are ready to begin ...");

        System.out.println("Please type the correct answers to the exam questions, one right after the other:    ");
        Scanner keyboard = new Scanner(System.in);
        char[] answersArray = null;
        while (answersArray == null) {
            String answers = keyboard.nextLine();
            if (answers.matches("^[ABCDE]+$")) {
                answersArray = answers.toCharArray();
            } else {
                System.out.println("The answer key can contain the characters A, B, C, D, and E. Please re-enter the answer key.");
            }
        }
        

        System.out.println("What is the name of the file containing each student's responses to the 10 questions?    ");
        Scanner inputFileScanner = null;
        while (inputFileScanner == null) {
            String inputFileName = keyboard.nextLine();
            File inputFile = new File(inputFileName);
            try {
            inputFileScanner = new Scanner(inputFile);
            } catch (FileNotFoundException e) {
                System.out.println("Unable to open file, please enter the file path and name again.");
            }
        }
        
        // get student answers
        ArrayList<char[]> studentAnswers = getStudentsAnswers(inputFileScanner, answersArray.length);

        // analyze answers
        analyzeAnswers(studentAnswers, answersArray);
    }

    /*
     * getStudentAnswers accepts the file scanner for the file containing the
     * student answers and the correct number of answers. It obtains each
     * students answers and prints them to the console. If a set of answers
     * contains an incorrect number of answers or an invalid answer it prints
     * this out and does not add it to the final list
     * 
     * 
     * @param Scanner Scanner that is scanning the input file with the student
     * answers
     * @param int The correct number of answers
     * @return ArrayList<char[]> An array list that contains each students
     * answers to the questions
     */
    private static ArrayList<char[]> getStudentsAnswers(Scanner inputFileScanner, int numAnswers) {
        ArrayList<char[]> studentAnswers = new ArrayList<>();

        int studentCounter = 0;
        while (inputFileScanner.hasNext()) {
            studentCounter++;
            String answers = inputFileScanner.nextLine();
            if (answers.length() != numAnswers) {
                System.out.printf("Student #%s's responses contains an incorrect number of answers.\n", studentCounter);
            } else if (!answers.matches("^[A-E, ]+$")) {
                System.out.printf("Student #%s's responses contains an invalid answer.\n", studentCounter);
            } else {
                System.out.printf("Student #%s's responses: %s\n", studentCounter, answers);
                studentAnswers.add(answers.toCharArray());
            }
        }

        System.out.println("We have reached end of file!");
        return studentAnswers;
    }

    /*
     * analyzeAnswers takes in the students answers to the exam and the correct
     * answers. The function prints out the students results to the exam, 
     * then prints out the percentage of answers for each question.
     * 
     * @param ArrayList<char[]> Array list containing the students answers to
     * the questions
     * @param char[] Array containing the correct answers to the exam
     */
    private static void analyzeAnswers(ArrayList<char[]> studentAnswers, char[] answersArray) {
        System.out.printf("Thank you for the data on %s students. Here's the analysis: \n", studentAnswers.size());

        System.out.println("Student #  Correct  Incorrect  Blank");
        System.out.println("~~~~~~~~~  ~~~~~~~  ~~~~~~~~~  ~~~~~");
        
        // process student answers and record question answers
        for (int i = 0; i < studentAnswers.size(); i++) {
            int correct = 0;
            int incorrect = 0;
            int blank = 0;

            for (int r = 0; r < answersArray.length; r++) {
                // how many questions did student[i] get right
                if (studentAnswers.get(i)[r] == ' ') {
                    blank++;
                } else if (studentAnswers.get(i)[r] == answersArray[r]) {
                    correct++;
                } else {
                    incorrect++;
                }
            }

            System.out.printf("    %d         %d         %d        %d  \n", i + 1, correct, incorrect, blank);
        }

        ArrayList<int[]> questionAnalysis = new ArrayList<>();
        for (int i = 0; i < answersArray.length; i++) {
            int[] answersCount = new int[6];
            for (int r = 0; r < studentAnswers.size(); r++) {
                 // how many students got question[i] right
                switch (studentAnswers.get(r)[i]) {
                    case 'A':
                        answersCount[0]++;
                        break;
                    case 'B':
                        answersCount[1]++;
                        break;
                    case 'C':
                        answersCount[2]++;
                        break;
                    case 'D':
                        answersCount[3]++;
                        break;
                    case 'E':
                        answersCount[4]++;
                        break;
                    case ' ':
                        answersCount[5]++;
                        break;
                }
            }
            questionAnalysis.add(answersCount);
        }

        // print out question analysis
        System.out.println("QUESTION ANALYSIS (* marks the correct response)");
        System.out.println("~~~~~~~~~~~~~~~~~");
        System.out.println();

        char[] possibleAnswers = {'A', 'B', 'C', 'D', 'E'};
        for (int i = 0; i < questionAnalysis.size(); i++) {
            System.out.printf("Question #%s:\n", i + 1);
            for (int r = 0; r < possibleAnswers.length; r++) {
                System.out.print(possibleAnswers[r]);
                if (possibleAnswers[r] == answersArray[i]) {
                    System.out.print('*');
                }
                System.out.print("  ");
            }
            System.out.print("Blank");
            System.out.println();

            int[] questionAnswers = questionAnalysis.get(i);
            System.out.printf("%d   %d  %d  %d  %d  %d\n", questionAnswers[0],
                questionAnswers[1], questionAnswers[2], questionAnswers[3], 
                questionAnswers[4], questionAnswers[5]);
            
            System.out.printf("%.1f%%  %.1f%%  %.1f%%  %.1f%%  %.1f%%  %.1f%%\n",
                (((double)questionAnswers[0]) / studentAnswers.size() * 100),
                (((double)questionAnswers[1]) / studentAnswers.size() * 100),
                (((double)questionAnswers[2]) / studentAnswers.size() * 100),
                (((double)questionAnswers[3]) / studentAnswers.size() * 100),
                (((double)questionAnswers[4]) / studentAnswers.size() * 100),
                (((double)questionAnswers[5]) / studentAnswers.size() * 100));

            System.out.println();
        }
    }
}
