// Tiny fake "book row" just for practice
public class BookLite {
    String title;
    String courseCode;
    double price;
    boolean required;

    BookLite(String title, String courseCode, double price, boolean required) {
        this.title = title;
        this.courseCode = courseCode;
        this.price = price;
        this.required = required;
    }
}