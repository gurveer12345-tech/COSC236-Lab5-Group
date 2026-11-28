
package lab5;

import java.util.ArrayList;

public class Member {

    private String name;
    private ArrayList<PaperBook> borrowedBooks;
    private BorrowingService borrowingService;

    public Member(String name) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingService = new BorrowingService();
    }

    public String getName() {
        return name;
    }

    public ArrayList<PaperBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Member: " + name;
    }

    public void borrowBook(PaperBook book) {

        BorrowingBookResult result =
                borrowingService.borrowBook(this, book);

        System.out.println(result.getBorrowingMessage());
    }

    public void returnBook(PaperBook book) {

        BorrowingBookResult result =
                borrowingService.returnBook(this, book);

        System.out.println(result.getBorrowingMessage());
    }

    // Used by BorrowingService to manage borrowed books

    void addBorrowedBook(PaperBook book) {
        borrowedBooks.add(book);
    }

    void removeBorrowedBook(PaperBook book) {
        borrowedBooks.remove(book);
    }

    public void listBorrowedBooks() {

        for (PaperBook book : borrowedBooks) {
            System.out.println(book);
        }
    }

    public int borrowedBooksCount() {
        return borrowedBooks.size();
    }

    public void returnAllBooks() {

        for (PaperBook book : borrowedBooks) {
            book.setIsAvailable(true);
        }

        borrowedBooks.clear();
    }
}
