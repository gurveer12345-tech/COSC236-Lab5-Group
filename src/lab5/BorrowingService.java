
package lab5;

public class BorrowingService implements BorrowingServiceAPI {

    private static final int BORROWING_LIMIT = 3;

    @Override
    public BorrowingBookResult borrowBook(Member member, PaperBook book) {

        if (member == null) {
            return new BorrowingBookResult(false,
                    "Borrowing failed: Member does not exist.");
        }

        if (book == null) {
            return new BorrowingBookResult(false,
                    "Borrowing failed: Book does not exist.");
        }

        if (member.getBorrowedBooks().contains(book)) {
            return new BorrowingBookResult(false,
                    "Borrowing failed: You have already borrowed this book.");
        }

        if (!book.getIsAvailable()) {
            return new BorrowingBookResult(false,
                    "Borrowing failed: This book is currently unavailable.");
        }

        if (member.borrowedBooksCount() >= BORROWING_LIMIT) {
            return new BorrowingBookResult(false,
                    "Borrowing failed: You cannot borrow more than 3 books.");
        }

        member.addBorrowedBook(book);
        book.setIsAvailable(false);

        return new BorrowingBookResult(true,
                "Successfully borrowed: " + book);
    }

    @Override
    public BorrowingBookResult returnBook(Member member, PaperBook book) {

        if (member == null) {
            return new BorrowingBookResult(false,
                    "Returning failed: Member does not exist.");
        }

        if (book == null) {
            return new BorrowingBookResult(false,
                    "Returning failed: Book does not exist.");
        }

        if (!member.getBorrowedBooks().contains(book)) {
            return new BorrowingBookResult(false,
                    "Returning failed: This member has not borrowed this book.");
        }

        member.removeBorrowedBook(book);
        book.setIsAvailable(true);

        return new BorrowingBookResult(true,
                "Successfully returned: " + book);
    }
}
