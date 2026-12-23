package lab.programs;

public class BookDriver {

    int bookId;
    String bookName;
    String author;
    double price;

    // Default constructor
    BookDriver() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Four-parameter constructor
    BookDriver(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // Two-parameter constructor
    BookDriver(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    // Three-parameter constructor
    BookDriver(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        BookDriver b1 = new BookDriver();

        BookDriver b2 = new BookDriver(102, "Java Programming", "James");

        BookDriver b3 = new BookDriver(103, "Python Programming");

        BookDriver b4 = new BookDriver(104, "Effective Java", "Josh", 450.0);

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}