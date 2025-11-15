import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;

public class PriceStatsDemo {
    public static void main(String[] args) {
        // Tiny hardcoded dataset
        ArrayList<Double> prices = new ArrayList<>();
        prices.add(59.99);
        prices.add(120.50);
        prices.add(89.95);
        prices.add(10.00);
        prices.add(39.99);

        // 1) Compute min, max, average by walking the list
        double min = prices.get(0);
        double max = prices.get(0);
        double sum = 0.0;

        for (double p : prices) {
            if (p < min) {
                min = p;
            }
            if (p > max) {
                max = p;
            }
            sum += p;
        }
        double avg = sum / prices.size();

        // 2) Compute median by sorting a copy
        ArrayList<Double> sorted = new ArrayList<>(prices);
        Collections.sort(sorted);
        int n = sorted.size();
        double median;
        if (n % 2 == 1) {
            // odd count
            median = sorted.get(n / 2);
        } else {
            // even count, average of middle two
            median = (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
        }

        System.out.println("Prices: " + prices);
        System.out.println("Min:    " + min);
        System.out.println("Max:    " + max);
        System.out.println("Avg:    " + avg);
        System.out.println("Median: " + median);

        // 3) Optional: export to a text file (mirror of exportPriceStats)
        Path out = Path.of("demo_price_stats.txt");
        try (PrintWriter outFile = new PrintWriter(Files.newBufferedWriter(out))) {
            outFile.printf("Count:  %d%n", n);
            outFile.printf("Min:    $%.2f%n", min);
            outFile.printf("Max:    $%.2f%n", max);
            outFile.printf("Avg:    $%.2f%n", avg);
            outFile.printf("Median: $%.2f%n", median);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        System.out.println("Wrote demo_price_stats.txt");
    }
}
