package librarymanagement;

import java.util.ArrayList;
import java.util.Scanner;

// Class representing a Book
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void borrowBook() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Issued";
        return bookId + " | " + title + " | " + author + " | " + status;
    }
}


// Class representing a Library Member
class Member {
    private String memberId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return memberId + " | " + name + " | Borrowed: " + borrowedBooks.size();
    }
}


// Library class that manages books and members
class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // ---------------- BOOK OPERATIONS ----------------
    public void addBook(String id, String title, String author) {
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }

    // ---------------- MEMBER OPERATIONS ----------------
    public void addMember(String id, String name) {
        members.add(new Member(id, name));
        System.out.println("Member added successfully!");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }
        for (Member m : members) {
            System.out.println(m);
        }
    }

    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    // ---------------- BORROW & RETURN ----------------
    public void borrowBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return;
        }

        book.borrowBook();
        member.borrowBook(book);
        System.out.println("Book issued successfully to " + member.getName());
    }

    public void returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null || book == null) {
            System.out.println("Invalid member or book ID.");
            return;
        }

        if (member.getBorrowedBooks().contains(book)) {
            book.returnBook();
            member.returnBook(book);
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("This member did not borrow this book.");
        }
    }
}


// ---------------- MAIN CLASS ----------------
public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(bid, title, author);
                    break;
                case 2:
                    library.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Member ID: ");
                    String mid = sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    library.addMember(mid, name);
                    break;
                case 4:
                    library.viewMembers();
                    break;
                case 5:
                    System.out.print("Enter Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    bid = sc.nextLine();
                    library.borrowBook(mid, bid);
                    break;
                case 6:
                    System.out.print("Enter Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    bid = sc.nextLine();
                    library.returnBook(mid, bid);
                    break;
                case 7:
                    System.out.println("Exiting the system... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}
