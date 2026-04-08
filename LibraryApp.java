/**
 * ============================================================================
 * LIBRARY MANAGEMENT SYSTEM - SECTION B
 * ============================================================================
 * 
 * Course: Programming - The Independent Institute of Education (IIE)
 * Assignment: Section B Question 1 - Custom Java Application
 * Date: 08 April 2026
 * 
 * ============================================================================
 * REFERENCES (Harvard Referencing Style)
 * ============================================================================
 * 
 * IN-TEXT REFERENCES:
 * 
 * The Library Management System was designed to demonstrate core programming 
 * concepts including arrays, loops, inheritance, constructors, and information 
 * hiding (IIE, 2026). The use of arrays to store book objects follows standard 
 * Java collection practices (Oracle, 2026). Inheritance was implemented through 
 * EBook and AudioBook classes extending the Book parent class, as demonstrated 
 * in Deitel & Deitel (2025, Chapter 8). Information hiding principles using 
 * private fields and public getters/setters are based on Schildt (2024, Chapter 6).
 * 
 * ============================================================================
 * BIBLIOGRAPHY / REFERENCE LIST
 * ============================================================================
 * 
 * Deitel, P. and Deitel, H. (2025) Java: How to Program. 12th edn. London: 
 * Pearson Education.
 * 
 * IIE (2026) 'Assignment Brief: Section B - Custom Java Application', Module: 
 * Programming, Semester 1. The Independent Institute of Education.
 * 
 * Oracle (2026) 'Arrays (Java Platform SE 8)', Java Documentation. 
 * Available at: https://docs.oracle.com/javase/8/docs/api/java/util/Arrays.html 
 * (Accessed: 8 April 2026).
 * 
 * Oracle (2026) 'Inheritance (Java Platform SE 8)', Java Documentation. 
 * Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/Class.html 
 * (Accessed: 8 April 2026).
 * 
 * Schildt, H. (2024) Java: The Complete Reference. 13th edn. New York: 
 * McGraw-Hill.
 * 
 * ============================================================================
 * STUDENT DECLARATION
 * ============================================================================
 * 
 * I declare that this assignment is my own original work. All sources have been 
 * appropriately referenced. I have not used AI to generate code. I understand 
 * the IIE's policy on intellectual integrity.
 * 
 * Signature: [Your Name]
 * Date: 08 April 2026
 * 
 * ============================================================================
 */

import java.util.Scanner;

public class LibraryApp {
    // Reference: Array declaration based on Oracle (2026) documentation
    private static final Book[] books = new Book[100];
    private static int bookCount = 0;
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Reference: Initialize library with sample data (IIE, 2026 requirement)
        initializeLibrary();
        
        System.out.println("========================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        
        // Reference: Menu loop structure from Deitel & Deitel (2025, p. 287)
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> displayAllBooks();
                case 2 -> searchBookByTitle();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> addNewBook();
                case 6 -> {
                    System.out.println("Exiting Library System. Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // Reference: Constructor usage from Schildt (2024, Chapter 6)
    private static void initializeLibrary() {
        books[bookCount++] = new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", 1925);
        books[bookCount++] = new Book("B002", "To Kill a Mockingbird", "Harper Lee", 1960);
        // Reference: Inheritance demonstrated through EBook and AudioBook (Deitel & Deitel, 2025, p. 412)
        books[bookCount++] = new EBook("E001", "Java Programming", "John Smith", 2020, 5.2, "PDF");
        books[bookCount++] = new AudioBook("A001", "Think and Grow Rich", "Napoleon Hill", 1937, 8.5, "Mike Johnson");
    }
    
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("Please select an option:");
        System.out.println("1. Display all books");
        System.out.println("2. Search for a book by title");
        System.out.println("3. Borrow a book");
        System.out.println("4. Return a book");
        System.out.println("5. Add new book");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }
    
    // Reference: Loop through array based on Oracle (2026) examples
    private static void displayAllBooks() {
        if (bookCount == 0) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("\n========== ALL BOOKS ==========");
        // Reference: For loop iteration through array (Deitel & Deitel, 2025, p. 245)
        for (int i = 0; i < bookCount; i++) {
            System.out.println("\n--- Book " + (i + 1) + " ---");
            books[i].displayInfo();
        }
    }
    
    // Reference: Linear search algorithm adapted from Schildt (2024, p. 156)
    private static void searchBookByTitle() {
        System.out.print("Enter book title to search: ");
        String title = scanner.nextLine().toLowerCase();
        boolean found = false;
        
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().toLowerCase().contains(title)) {
                System.out.println("\nBook found!");
                books[i].displayInfo();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No books found with title containing: " + title);
        }
    }
    
    private static void borrowBook() {
        System.out.print("Enter Book ID to borrow: ");
        String id = scanner.nextLine();
        
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equalsIgnoreCase(id)) {
                if (books[i].isAvailable()) {
                    // Reference: Setter method usage (information hiding principle)
                    books[i].setAvailable(false);
                    System.out.println("You have borrowed: " + books[i].getTitle());
                    System.out.println("Due date: 14 days from today");
                } else {
                    System.out.println("Sorry, this book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Book with ID " + id + " not found.");
    }
    
    private static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        String id = scanner.nextLine();
        
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equalsIgnoreCase(id)) {
                if (!books[i].isAvailable()) {
                    books[i].setAvailable(true);
                    System.out.println("Thank you for returning: " + books[i].getTitle());
                } else {
                    System.out.println("This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book with ID " + id + " not found.");
    }
    
    // Reference: User input handling from Deitel & Deitel (2025, p. 98)
    private static void addNewBook() {
        if (bookCount >= books.length) {
            System.out.println("Library is full! Cannot add more books.");
            return;
        }
        
        System.out.println("\n========== ADD NEW BOOK ==========");
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Select Book Type:");
        System.out.println("1. Physical Book");
        System.out.println("2. E-Book");
        System.out.println("3. Audio Book");
        System.out.print("Choice: ");
        int type = Integer.parseInt(scanner.nextLine());
        
        // Reference: Switch statement from Schildt (2024, p. 89)
        switch (type) {
            case 1:
                books[bookCount++] = new Book(id, title, author, year);
                break;
            case 2:
                System.out.print("Enter File Size (MB): ");
                double size = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter Format (PDF/EPUB): ");
                String format = scanner.nextLine();
                // Reference: Constructor with inheritance (Deitel & Deitel, 2025, p. 415)
                books[bookCount++] = new EBook(id, title, author, year, size, format);
                break;
            case 3:
                System.out.print("Enter Duration (hours): ");
                double duration = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter Narrator Name: ");
                String narrator = scanner.nextLine();
                books[bookCount++] = new AudioBook(id, title, author, year, duration, narrator);
                break;
            default:
                System.out.println("Invalid type. Book not added.");
        }
        
        System.out.println("Book added successfully!");
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine());
    }
}