package oopPackage;

import java.util.ArrayList;

public class MemberClass {
    private String name;
    private String memberId;
    private ArrayList<BookClass> borrowedBooks;

    public MemberClass(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public boolean borrowBook(BookClass book) {
        if (book != null && book.isAvailable()) {
            if (book.borrowBook()) {
                borrowedBooks.add(book);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(BookClass book) {
        if (book != null && borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            return true;
        }
        return false;
    }

    public ArrayList<BookClass> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }

    public String getMemberInfo() {
        return String.format("Member ID: %s | Name: %s | Books Borrowed: %d",
                memberId, name, borrowedBooks.size());
    }
}