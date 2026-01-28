/**
 * HelloWorld.java
 * A simple Java program to demonstrate
 * Java environment setup and execution.
 */

public class HelloWorld {

    // Main method: Entry point of Java program
    public static void main(String[] args) {

        // Printing a message
        System.out.println("Hello, World!");

        // Printing command-line arguments if any
        if (args.length > 0) {
            System.out.println("Command-line arguments:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + (i + 1) + ": " + args[i]);
            }
        } else {
            System.out.println("No command-line arguments provided.");
        }
    }
}
