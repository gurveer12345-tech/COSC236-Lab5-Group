
package lab5;

public interface BorrowingServiceAPI {

    BorrowingBookResult borrowBook(Member member, PaperBook book);

    BorrowingBookResult returnBook(Member member, PaperBook book);
}
