package com.yurii.pavlenko;

import java.util.Scanner;

/**
 * Digital Business Card Generator.
 * Implements user data capture and professional string formatting
 * using String.format with platform-independent line separators.
 */

public class Task_23_App {
    public static void main(String[] args) {
        // Initialize Scanner for reading user input
        Scanner console = new Scanner(System.in);

        // Capture user data: name (String) and age (int)
        String name = console.nextLine();
        int age = console.nextInt();

        // Business Logic: Format the data into a reusable String template
        // %s = String, %d = Integer, %n = newline
        String card = String.format("My name is %s, I am %d years old.%n", name, age);

        // UI Layer: Present the formatted output to the console
        System.out.print(card);

        // Close resource stream
        console.close();
    }
}