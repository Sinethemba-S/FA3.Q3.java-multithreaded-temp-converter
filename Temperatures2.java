/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package temperatures2;

import java.io.*;
import java.util.*;
import java.sql.*;

/**
 * Temperature conversion program
 * Demonstrates:
 * - String validation
 * - Conversion (Celsius → Fahrenheit)
 * - Collections (ArrayList)
 * - File handling
 * - Multithreading
 * - Simulated JDBC
 * - Exception handling
 */
 
// Thread class used to write data to file in parallel
class FileWriterThread extends Thread {

    private final double temperature; // stores temperature value

    // Constructor
    public FileWriterThread(double temperature) {
        this.temperature = temperature;
    }

    // This method runs when the thread starts
    @Override
    public void run() {

        // Write temperature to file
        try (FileWriter fw = new FileWriter("temperatures.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(temperature + "\n"); // write value
            bw.flush(); // ensure data is saved

        } catch (IOException e) {
            // Handle file errors
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}

// Main class
public class Temperatures2 {

    // Collection to store all converted temperatures
    static ArrayList<Double> temperatures = new ArrayList<>();

    /**
     * Method to convert Celsius to Fahrenheit
     */
    public static double convertToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    /**
     * Method to validate and convert string to double
     */
    public static double parseTemperature(String input) throws NumberFormatException {
        return Double.parseDouble(input);
    }

    /**
     * Method to read previously saved temperatures from file
     */
    public static void readFromFile() {

        System.out.println("Previous temperatures from file:");

        try (BufferedReader br = new BufferedReader(new FileReader("temperatures.txt"))) {

            String line;

            // Read file line by line
            while ((line = br.readLine()) != null) {
                System.out.println("Stored temp: " + line);
            }

        } catch (IOException e) {
            // If file does not exist
            System.out.println("No previous records found.");
        }
    }

    /**
     * Simulated database interaction method
     */
    public static void saveToDatabase(double temp) {

        // No real DB required, just simulation
        System.out.println("Simulated DB save: " + temp);
    }

    /**
     * Main method - program starts here
     */
    public static void main(String[] args) {

        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Load previous records from file
        readFromFile();

        // Loop runs until user exits
        while (true) {

            try {

                // Ask user for temperature input
                System.out.print("\nEnter Celsius temperature (or 'exit'): ");
                String input = scanner.nextLine();

                // Exit condition
                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                // Convert string to double (validation step)
                double celsius = parseTemperature(input);

                // Convert Celsius to Fahrenheit
                double fahrenheit = convertToFahrenheit(celsius);

                // Display result
                System.out.println("Fahrenheit: " + fahrenheit);

                // Store result in collection
                temperatures.add(fahrenheit);

                // Display all stored results
                System.out.println("All converted values:");
                for (double temp : temperatures) {
                    System.out.println(temp);
                }

                // Start thread for file writing
                FileWriterThread thread = new FileWriterThread(fahrenheit);
                thread.start();

                // Save to database (simulation)
                saveToDatabase(fahrenheit);

                // Garbage collection awareness
                // Removing reference allows memory to be freed
                thread = null;

            } catch (NumberFormatException e) {

                // Handle invalid input (non-numeric)
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }

        // Close scanner to prevent memory leaks
        scanner.close();

        // End message
        System.out.println("Program ended.");
    }
}