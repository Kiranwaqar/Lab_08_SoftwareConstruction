import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * ---------------------------------------------------------------------------
 * Program Title: Recursive File Search
 * ---------------------------------------------------------------------------
 * Functional Requirements:
 *  1. The program prompts the user to:
 *      - Enter a directory path.
 *      - Enter one or more file names (comma-separated).
 *      - Specify whether the search should be case-sensitive or not.
 *  2. The program recursively searches through the directory and its subdirectories.
 *  3. Displays the number of times each file appears and their absolute paths.
 *  4. Handles invalid directories and exceptions gracefully.
 */
public class RecursiveFileSearch {
    /**
     * Recursively searches for a file within a directory and its subdirectories.
     *
     * @param directory     The starting directory to search.
     * @param fileName      The name of the file to search for.
     * @param caseSensitive True for case-sensitive search, false otherwise.
     * @param foundPaths    List to store the absolute paths of found files.
     */
    // Recursive function to search for a file within a directory and its subdirectories
    public static void searchFile(File directory, String fileName, boolean caseSensitive, List<String> foundPaths) {
        if (directory == null || !directory.exists()) return;

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                // Recursive call
                searchFile(file, fileName, caseSensitive, foundPaths);
            } else {
                if (caseSensitive) {
                    if (file.getName().equals(fileName)) {
                        foundPaths.add(file.getAbsolutePath());
                    }
                } else {
                    if (file.getName().equalsIgnoreCase(fileName)) {
                        foundPaths.add(file.getAbsolutePath());
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter directory path: ");
            String directoryPath = input.nextLine();
            File directory = new File(directoryPath);

            if (!directory.exists() || !directory.isDirectory()) {
                System.out.println("Error: The specified directory does not exist.");
                return;
            }

            System.out.print("Enter file names to search (comma-separated): ");
            String[] fileNames = input.nextLine().split(",");

            System.out.print("Case-sensitive search? (yes/no): ");
            boolean caseSensitive = input.nextLine().trim().equalsIgnoreCase("yes");

            for (String fileName : fileNames) {
                fileName = fileName.trim();
                List<String> foundPaths = new ArrayList<>();

                searchFile(directory, fileName, caseSensitive, foundPaths);

                if (foundPaths.isEmpty()) {
                    System.out.println("File \"" + fileName + "\" not found.");
                } else {
                    System.out.println("File \"" + fileName + "\" found " + foundPaths.size() + " time(s):");
                    for (String path : foundPaths) {
                        System.out.println(" → " + path);
                    }
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
