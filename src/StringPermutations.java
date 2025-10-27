import java.util.*;
/**
 * StringPermutations
 * Features:
 * - Recursive generation of permutations using character swapping.
 * - Iterative generation of permutations using Heap’s Algorithm.
 * - Option to include or exclude duplicate permutations.
 * - Handles invalid or empty input with proper error handling.
 */
public class StringPermutations {
    /**
     * Recursively generates all permutations of a given string.
     *
     * @param prefix   The part of the string that has been fixed so far.
     * @param remaining The remaining characters to be permuted.
     * @param result   A Set to store unique permutations generated during recursion.
     *
     * @return void (results are stored in the provided Set)
     */
    // Recursive function to generate all permutations of a string
    public static void generatePermutations(String prefix, String remaining, Set<String> result) {
        if (remaining.length() == 0) {
            result.add(prefix);
        } else {
            for (int i = 0; i < remaining.length(); i++) {
                String newPrefix = prefix + remaining.charAt(i);
                String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
                generatePermutations(newPrefix, newRemaining, result);
            }
        }
    }

    // Non-recursive (iterative) version using Heap's Algorithm
    public static List<String> iterativePermutations(String str) {
        List<String> result = new ArrayList<>();
        if (str == null || str.isEmpty()) return result;

        char[] chars = str.toCharArray();
        int n = chars.length;
        int[] c = new int[n];
        result.add(new String(chars));

        int i = 0;
        while (i < n) {
            if (c[i] < i) {
                if (i % 2 == 0) {
                    swap(chars, 0, i);
                } else {
                    swap(chars, c[i], i);
                }
                result.add(new String(chars));
                c[i]++;
                i = 0;
            } else {
                c[i] = 0;
                i++;
            }
        }
        return result;
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter a string: ");
            String str = input.nextLine();

            if (str.isEmpty()) {
                System.out.println("Error: String cannot be empty.");
                return;
            }

            System.out.print("Include duplicate permutations? (yes/no): ");
            boolean includeDuplicates = input.nextLine().trim().equalsIgnoreCase("yes");

            Set<String> result = includeDuplicates ? new LinkedHashSet<>() : new TreeSet<>();

            generatePermutations("", str, result);

            System.out.println("\nRecursive Permutations:");
            result.forEach(System.out::println);

            System.out.println("\nIterative (Non-recursive) Permutations:");
            List<String> iterative = iterativePermutations(str);
            iterative.forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
