package com.csc320.ct4;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * GradeStatistics - A program to calculate statistics for 10 student grades
 * 
 * Uses a for-loop to read ten floating-point grades from user input, validates
 * each entry, and calculates average, maximum, and minimum grades.
 */
public class GradeStatistics {
    
    // Constants
    private static final int NUM_GRADES = 10;
    private static final double MIN_VALID_GRADE = 0.0;
    private static final double MAX_VALID_GRADE = 100.0;
    
    /**
     * Main method which executes the grade statistics program
     */
    public static void main(String[] args) {
        // Declare variables for calculations
        double gradeSum;
        double currentGrade = 0;
        double average;
        double maxGrade;
        double minGrade;
        
        int gradeCounter;
        boolean isValidInput;
        
        Scanner scanner;
        
        // Initialize input scanner
        scanner = new Scanner(System.in);
        
        // Initialize statistical variables
        gradeSum = 0.0;
        maxGrade = Double.NEGATIVE_INFINITY;
        minGrade = Double.POSITIVE_INFINITY;
        
        System.out.println("========================================");
        System.out.println("    Grade Statistics Calculator");
        System.out.println("========================================");
        System.out.println("Enter 10 grades (0-100):\n");
        
        // For-loop is used since iteration count of NUM_GRADES is known
        for (gradeCounter = 1; gradeCounter <= NUM_GRADES; gradeCounter++) {
            // Prompt user for input
            System.out.printf("Enter grade %d: ", gradeCounter);
            
            // Input validation loop to prevent endless loop
            // Continues prompting until valid value within 0.0 and 100.0 is received
            isValidInput = false;
            
            while (isValidInput == false) {
                try {
                    currentGrade = scanner.nextDouble();
                    
                    if (currentGrade < MIN_VALID_GRADE || 
                        currentGrade > MAX_VALID_GRADE) {
                        // Input is invalid - out of range
                        System.out.print("Invalid grade. Please enter a grade between 0 and 100: ");
                    }
                    else {
                        isValidInput = true;
                    }
                }
                catch (InputMismatchException e) {
                    // Input is invalid - not a number
                    System.out.print("Invalid input. Please enter a numeric grade between 0 and 100: ");
                    scanner.next(); // Clear the invalid input from scanner buffer
                }
            }
            
            // Accumulate sum for average calculation
            gradeSum += currentGrade;
            
            // Update maximum grade if current grade is higher
            if (currentGrade > maxGrade) {
                maxGrade = currentGrade;
            }
            
            // Update minimum grade if current grade is lower
            if (currentGrade < minGrade) {
                minGrade = currentGrade;
            }
        }
        
        // Calculate average from accumulated sum
        average = gradeSum / NUM_GRADES;
        
        // Display results formatted to 2 decimal places
        System.out.println();
        System.out.println("========================================");
        System.out.println("         Grade Statistics");
        System.out.println("========================================");
        System.out.printf("Average:  %.2f%n", average);
        System.out.printf("Maximum:  %.2f%n", maxGrade);
        System.out.printf("Minimum:  %.2f%n", minGrade);
        System.out.println("========================================");
        
        // Close input scanner to release system resources
        scanner.close();
    }
}