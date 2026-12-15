import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingUtility {

    static Scanner scanner = new Scanner(System.in);
    static String fileName = "internship.txt";

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== FILE HANDLING UTILITY =====");
            System.out.println("1. Write to File");
            System.out.println("2. Read File");
            System.out.println("3. Append to File");
            System.out.println("4. Modify File Content");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    writeFile();
                    break;

                case 2:
                    readFile();
                    break;

                case 3:
                    appendFile();
                    break;

                case 4:
                    modifyFile();
                    break;

                case 5:
                    System.out.println("Exiting File Handling Utility...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        scanner.close();
    }

    // Write content to a file
    static void writeFile() {
        try {
            System.out.print("Enter text to write: ");
            String content = scanner.nextLine();

            FileWriter writer = new FileWriter(fileName);
            writer.write(content);
            writer.close();

            System.out.println("File written successfully!");

        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        }
    }

    // Read content from a file
    static void readFile() {
        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("File does not exist. Please write to it first.");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- File Content ---");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }

    // Append new content to an existing file
    static void appendFile() {
        try {
            System.out.print("Enter text to append: ");
            String content = scanner.nextLine();

            FileWriter writer = new FileWriter(fileName, true);
            writer.write("\n" + content);
            writer.close();

            System.out.println("Content appended successfully!");

        } catch (IOException e) {
            System.out.println("Error while appending: " + e.getMessage());
        }
    }

    // Modify existing content in the file
    static void modifyFile() {
        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("File does not exist. Please write to it first.");
                return;
            }

            System.out.print("Enter text to replace: ");
            String oldText = scanner.nextLine();

            System.out.print("Enter new text: ");
            String newText = scanner.nextLine();

            // Read the current file content
            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder content = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();

            // Replace the old text with new text
            String updatedContent = content.toString().replace(oldText, newText);

            // Write the modified content back to the file
            FileWriter writer = new FileWriter(file);
            writer.write(updatedContent);
            writer.close();

            System.out.println("File modified successfully!");

        } catch (IOException e) {
            System.out.println("Error while modifying file: " + e.getMessage());
        }
    }
}
