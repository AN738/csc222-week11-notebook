import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TopNScoresDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> scores = new ArrayList<>();
        scores.add(92.5);
        scores.add(78.0);
        scores.add(100.0);
        scores.add(85.5);
        scores.add(88.0);

        System.out.println("Scores: " + scores);

        int n;
        while (true) {
            System.out.print("Enter N for Top-N (1.." + scores.size() + "): ");
            String line = sc.nextLine().trim();
            try {
                n = Integer.parseInt(line);
                if (n >= 1 && n <= scores.size()) {
                    break;
                }
                System.out.println("Please enter a value between 1 and " + scores.size());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }

        // Make a copy so we don't destroy the original order
        ArrayList<Double> copy = new ArrayList<>(scores);

        // Sort descending (largest first)
        copy.sort((a, b) -> Double.compare(b, a));

        // Take the first N
        ArrayList<Double> topN = new ArrayList<>(copy.subList(0, n));

        System.out.println("Top " + n + " scores = " + topN);

        double total = 0.0;
        for (double s : topN) {
            total += s;
        }
        double avg = total / n;

        System.out.println("Top-" + n + " total = " + total);
        System.out.println("Top-" + n + " average = " + avg);

        // Optional: mirror exportTopN’s file output
        Path outPath = Path.of("top" + n + "_scores.txt");
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(outPath))) {
            out.printf("%-4s %10s%n", "#", "Score");
            out.println("----------------");
            int rank = 1;
            for (double s : topN) {
                out.printf("%-4d %10.2f%n", rank++, s);
            }
            out.println("----------------");
            out.printf("Total:   %.2f%n", total);
            out.printf("Average: %.2f%n", avg);
        } catch (IOException e) {
            System.out.println("Error writing " + outPath + ": " + e.getMessage());
        }

        System.out.println("Saved: " + outPath);
    }
}
