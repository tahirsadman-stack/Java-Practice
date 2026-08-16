import java.util.Scanner;

// 1. The Abstract Class
// We use the 'abstract' keyword. This means we cannot create a direct instance of 'Book'.
abstract class Book {
    protected String name;
    protected String author;

    // Default constructor
    public Book() {}

    // Parameterized constructor
    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    // Abstract methods: They have no body here. Subclasses MUST override them.
    public abstract void displayInfo();
    public abstract boolean isRecommendedForAge(int age);
}

// 2. Subclass for Fiction Books
class FictionBook extends Book {
    private String genre;

    public FictionBook(String name, String author, String genre) {
        super(name, author); // Call the superclass (Book) constructor
        this.genre = genre;
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    // Providing implementation for the abstract methods
    @Override
    public void displayInfo() {
        System.out.println("Fiction Book: " + name);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
    }

    @Override
    public boolean isRecommendedForAge(int age) {
        // Fiction is recommended for age 14 and above
        return age >= 14; 
    }
}

// 3. Subclass for Non-Fiction Books
class NonFictionBook extends Book {
    private String subject;

    public NonFictionBook(String name, String author, String subject) {
        super(name, author);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public void displayInfo() {
        System.out.println("Non-Fiction Book: " + name);
        System.out.println("Author: " + author);
        System.out.println("Subject: " + subject);
    }

    @Override
    public boolean isRecommendedForAge(int age) {
        // Non-fiction is recommended for age 18 and above
        return age >= 18; 
    }
}

// 4. Main Class to test the implementation
public class Abstraction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // We can use the superclass reference to hold subclass objects (Polymorphism)
        Book myFiction = new FictionBook("The Hobbit", "J.R.R. Tolkien", "Fantasy");
        Book myNonFiction = new NonFictionBook("Sapiens", "Yuval Noah Harari", "History");

        System.out.print("Enter your age to check book recommendations: ");
        int userAge = scanner.nextInt();

        System.out.println("\n--- Checking Fiction Book ---");
        myFiction.displayInfo();
        System.out.println("Recommended for you? " + myFiction.isRecommendedForAge(userAge));

        System.out.println("\n--- Checking Non-Fiction Book ---");
        myNonFiction.displayInfo();
        System.out.println("Recommended for you? " + myNonFiction.isRecommendedForAge(userAge));
        
        scanner.close();
    }
}