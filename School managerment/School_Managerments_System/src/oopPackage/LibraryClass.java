package oopPackage;

import java.util.ArrayList;

public class LibraryClass {
    private ArrayList<BookClass> books;
    private ArrayList<MemberClass> members;

    public LibraryClass() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(BookClass book) {
        if (book != null && !books.contains(book)) {
            books.add(book);
            System.out.println("Book added: " + book.getTitle());
        }
    }

    public void addMember(MemberClass member) {
        if (member != null && !members.contains(member)) {
            members.add(member);
            System.out.println("Member added: " + member.getName());
        }
    }

    public BookClass findBookByTitle(String title) {
        for (BookClass book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public MemberClass findMemberById(String memberId) {
        for (MemberClass member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        System.out.println("\n=== ALL BOOKS IN LIBRARY ===");
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            BookClass book = books.get(i);
            String status = book.isAvailable() ? "AVAILABLE" : "BORROWED";
            System.out.printf("%d. %s by %s - %s%n",
                    (i + 1), book.getTitle(), book.getAuthor(), status);
        }
        System.out.println("Total books: " + books.size());
    }

    public void displayAllMembers() {
        System.out.println("\n=== ALL LIBRARY MEMBERS ===");
        if (members.isEmpty()) {
            System.out.println("No members registered in the library.");
            return;
        }

        for (MemberClass member : members) {
            System.out.println(member.getMemberInfo());
            ArrayList<BookClass> borrowedBooks = member.getBorrowedBooks();

            if (!borrowedBooks.isEmpty()) {
                System.out.println("  Currently borrowing:");
                for (BookClass book : borrowedBooks) {
                    System.out.println("    - " + book.getTitle());
                }
            } else {
                System.out.println("  No books currently borrowed");
            }
            System.out.println();
        }
        System.out.println("Total members: " + members.size());
    }

    public ArrayList<BookClass> getAllBooks() {
        return new ArrayList<>(books);
    }

    public ArrayList<MemberClass> getAllMembers() {
        return new ArrayList<>(members);
    }

    public int getTotalBooks() {
        return books.size();
    }

    public int getTotalMembers() {
        return members.size();
    }
}