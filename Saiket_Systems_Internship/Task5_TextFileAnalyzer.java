import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Task5_TextFileAnalyzer {

    static class AnalysisResult {
        int lineCount = 0;
        int wordCount = 0;
        long charCount = 0;
        String fullText = "";
    }

    public static AnalysisResult analyzeFile(String filePath) throws IOException {
        AnalysisResult result = new AnalysisResult();
        StringBuilder textBuilder = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.lineCount++;
                result.charCount += line.length();
                textBuilder.append(line).append("\n");

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    result.wordCount += words.length;
                }
            }
        }

        result.fullText = textBuilder.toString();
        return result;
    }

    public static int countWordOccurrences(String text, String searchWord) {
        if (searchWord == null || searchWord.isEmpty()) {
            return 0;
        }
        String[] words = text.toLowerCase().split("\\W+");
        int count = 0;
        for (String w : words) {
            if (w.equals(searchWord.toLowerCase())) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.println("          Text File Analyzer");
        

        System.out.print("\nEnter the path of the text file to analyze: ");
        String filePath = sc.nextLine().trim();

        try {
            AnalysisResult result = analyzeFile(filePath);

            System.out.println("\n--- Analysis Report ---");
            System.out.println("File: " + filePath);
            System.out.println("Total Lines     : " + result.lineCount);
            System.out.println("Total Words     : " + result.wordCount);
            System.out.println("Total Characters: " + result.charCount);

            boolean searching = true;
            while (searching) {
                System.out.print("\nEnter a word to search for (or type 'exit' to quit): ");
                String searchWord = sc.nextLine().trim();

                if (searchWord.equalsIgnoreCase("exit")) {
                    searching = false;
                } else if (searchWord.isEmpty()) {
                    System.out.println("Please enter a valid word.");
                } else {
                    int occurrences = countWordOccurrences(result.fullText, searchWord);
                    System.out.println("The word \"" + searchWord + "\" appears " + occurrences + " time(s).");
                }
            }

        } catch (IOException e) {
            System.out.println("Error: Could not read the file. Please check the file path and try again.");
            System.out.println("Details: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
