import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;



public class CourseReportMiniDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =========================
        // Step 1: Sample book list
        // =========================
        // We’re intentionally including duplicates to simulate messy or repeated data.
        ArrayList<BookLite> books = new ArrayList<>();
        books.add(new BookLite("Intro to Java", "CSC 222", 79.99, true));
        books.add(new BookLite("Algorithms", "CSC 223", 99.50, true));
        books.add(new BookLite("Debugging Guide", "CSC 222", 39.95, false));
        books.add(new BookLite("Study Skills", "", 25.00, false)); // no course assigned (inventory only)

        // --- Duplicate entries ---
        books.add(new BookLite("Intro to Java", "CSC 222", 79.99, true));  // duplicate
        books.add(new BookLite("Debugging Guide", "CSC 222", 39.95, false)); // duplicate
        books.add(new BookLite("Algorithms", "CSC 223", 99.50, true)); // duplicate of CSC 223

        // Quick guard to ensure there’s something to process
        if (books.isEmpty()) {
            System.out.println("No data loaded.");
            return;
        }

        // =========================
        // Step 2: Ask user for course code
        // =========================
        System.out.print("Enter course code (e.g., CSC 222): ");
        String code = sc.nextLine().trim();

        // If the user doesn’t enter anything, we stop early
        if (code.isEmpty()) {
            System.out.println("Course code cannot be blank.");
            return;
        }

        // Normalize user input to lowercase so we can match regardless of capitalization
        String norm = code.toLowerCase(Locale.ROOT);

        // =========================
        // Step 3: Filter books that match the given course code
        // =========================
        ArrayList<BookLite> matches = new ArrayList<>();
        for (BookLite b : books) {
            // Ignore inventory-only books (no course code)
            if (!b.courseCode.isBlank() &&
                    b.courseCode.toLowerCase(Locale.ROOT).equals(norm)) {
                matches.add(b);
            }
        }

        // If no matches found, stop here
        if (matches.isEmpty()) {
            System.out.println("No books found for " + code);
            return;
        }

        // =========================
        // Step 4: Deduplicate by Title
        // =========================
        // We’ll keep two lists:
        //  1) uniqueBooks — list of distinct books (by title)
        //  2) duplicates  — list of repeated books (ignored for totals)
        ArrayList<BookLite> uniqueBooks = new ArrayList<>();
        ArrayList<BookLite> duplicates = new ArrayList<>();

        for (BookLite b : matches) {
            boolean isDuplicate = false;

            // Check if this book already exists in the unique list
            for (BookLite u : uniqueBooks) {
                if (u.title.equalsIgnoreCase(b.title)) {
                    // Found a duplicate title — mark it and stop checking
                    isDuplicate = true;
                    duplicates.add(b);
                    break;
                }
            }

            // If it’s not a duplicate, add it to the unique list
            if (!isDuplicate) {
                uniqueBooks.add(b);
            }
        }

        // =========================
        // Step 5: Compute totals
        // =========================
        double requiredTotal = 0.0;
        double optionalTotal = 0.0;

        // Print header
        System.out.println("\nBooks for " + code + ":");

        // Loop through all unique books and print their details
        for (BookLite b : uniqueBooks) {
            System.out.printf("  %-20s $%6.2f (%s)%n",
                    b.title, b.price, b.required ? "Required" : "Optional");

            // Add to correct subtotal
            if (b.required) {
                requiredTotal += b.price;
            } else {
                optionalTotal += b.price;
            }
        }

        // Grand total = required + optional
        double grand = requiredTotal + optionalTotal;

        // =========================
        // Step 6: Print summary totals
        // =========================
        System.out.println();
        System.out.printf("Required total: $%.2f%n", requiredTotal);
        System.out.printf("Optional total: $%.2f%n", optionalTotal);
        System.out.printf("Grand total:    $%.2f%n", grand);

        // Display a summary of how many books were unique vs. duplicates ignored
        System.out.printf("(%d unique books; %d duplicates ignored)%n",
                uniqueBooks.size(), duplicates.size());
    }
}
