class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this();
        this.id = id;
        this.title = title;
        this.year = year;
    }

    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2.0;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        if (isRestricted) {
            return 0;
        }
        return super.lateFee(days);
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);

        if (isRestricted) {
            System.out.println("Cannot be borrowed.");
            System.out.println("Late Fee: Not Applicable");
        }
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {

        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        this(m.id, m.title, m.year, m.issueNumber, m.publisher);
    }

    double lateFee(int days) {
        return days * 1.0;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

public class Main {
    public static void main(String[] args) {

        Book b1 = new Book(
            101, "Java Programming", 2025, "James", 500
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Java Reference", 2024,
            "John", 600, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Technology Today", 2026, 10, "ABC Publications"
        );

        // Copy existing records
        Book b2 = new Book(b1);
        Magazine m2 = new Magazine(m1);

        LibraryItem[] items = {
            b1, r1, m1, b2, m2
        };

        System.out.println("LIBRARY CATALOGUE");

        for (LibraryItem item : items) {
            System.out.println("\n------------------");
            item.display();
        }

        System.out.println("\nTotal Library Items Created: "
                           + LibraryItem.count);
    }
}