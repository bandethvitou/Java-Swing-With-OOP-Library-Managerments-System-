import oopPackage.BookClass;
import oopPackage.LibraryClass;
import oopPackage.MemberClass;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SCHOOL LIBRARY MANAGEMENT SYSTEM ===\n");

        LibraryClass library = new LibraryClass();

        System.out.println("1. ADDING BOOKS TO LIBRARY:");
        BookClass book1 = new BookClass(1L, "Mathematics", "Dr. Smith", "MATH-001");
        BookClass book2 = new BookClass(2L, "Science", "Dr. Johnson", "SCI-002");
        BookClass book3 = new BookClass(3L, "History", "Prof. Brown", "HIS-003");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("✓ Added 3 books to the library\n");

        System.out.println("2. ADDING MEMBERS TO LIBRARY:");
        MemberClass member1 = new MemberClass("Alice Cooper", "STU001");
        MemberClass member2 = new MemberClass("Bob Wilson", "STU002");

        library.addMember(member1);
        library.addMember(member2);

        System.out.println("✓ Added 2 members to the library\n");

        System.out.println("3. INITIAL LIBRARY STATUS:");
        library.displayAllBooks();
        library.displayAllMembers();

        System.out.println("\n4. DEMONSTRATING BOOK BORROWING:");
        boolean borrowSuccess1 = member1.borrowBook(book1);
        if (borrowSuccess1) {
            System.out.println("✓ " + member1.getName() + " successfully borrowed: " + book1.getTitle());
        }

        boolean borrowSuccess2 = member1.borrowBook(book2);
        if (borrowSuccess2) {
            System.out.println("✓ " + member1.getName() + " successfully borrowed: " + book2.getTitle());
        }

        System.out.println("\n5. DEMONSTRATING UNAVAILABLE BOOK BORROWING:");
        boolean borrowFail = member2.borrowBook(book1);
        if (!borrowFail) {
            System.out.println("✗ " + member2.getName() + " failed to borrow '" + book1.getTitle() + "' - Book is already borrowed!");
        }

        boolean borrowSuccess3 = member2.borrowBook(book3);
        if (borrowSuccess3) {
            System.out.println("✓ " + member2.getName() + " successfully borrowed: " + book3.getTitle());
        }

        System.out.println("\n6. STATUS AFTER BORROWING:");
        library.displayAllBooks();
        library.displayAllMembers();

        System.out.println("\n7. DEMONSTRATING BOOK RETURNING:");
        boolean returnSuccess = member1.returnBook(book1);
        if (returnSuccess) {
            System.out.println("✓ " + member1.getName() + " successfully returned: " + book1.getTitle());
        }

        System.out.println("\n8. FINAL LIBRARY STATUS:");
        library.displayAllBooks();
        library.displayAllMembers();

        System.out.println("\n=== LIBRARY SYSTEM DEMONSTRATION COMPLETE ===");
    }
}