package com.onehundreddays.phaseOne;

import java.util.Scanner;

public class DayFour {
    //  Reading console input with 'Scanner' and formatting output with 'System.out.printf'
    public static void main(String[] args) {
        //  ---- Reading Console Input with Scanner ----
        //  Construct a Scanner object
        Scanner scanner = new Scanner(System.in);
        //  Prompt the user for input
        System.out.println("Enter a number: ");
        //  Read the user's input
        int userInput = scanner.nextInt();
        //  ---- Formatting output with System.out.printf ----
        //  Display the input back to the user using formatted output
        System.out.printf("You entered: %d%n", userInput);
        //  Close the scanner
        scanner.close();
    }
}
