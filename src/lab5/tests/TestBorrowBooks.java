
package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab5.Member;
import lab5.PaperBook;
import lab5.BorrowingService;
import lab5.BorrowingBookResult;

class TestBorrowBooks {

    private Member member1;
    private Member member2;
    private BorrowingService borrowingService;

    private PaperBook book1;
    private PaperBook book2;
    private PaperBook book3;
    private PaperBook book4;

    @BeforeEach
    void setUp() {

        member1 = new Member("Alice");
        member2 = new Member("Bob");

        borrowingService = new BorrowingService();

        book1 = new PaperBook("Dune");
        book2 = new PaperBook("1984");
        book3 = new PaperBook("Moby Dick");
        book4 = new PaperBook("The Hobbit");

        book1.setIsAvailable(true);
        book2.setIsAvailable(true);
        book3.setIsAvailable(true);
        book4.setIsAvailable(true);
    }

    // Test 1: Successfully borrow a book
    @Test
    void testBorrowAvailableBook() {

        BorrowingBookResult result =
                borrowingService.borrowBook(member1, book1);

        assertTrue(result.isSuccess());
        assertFalse(book1.getIsAvailable());
        assertEquals(1, member1.borrowedBooksCount());
    }

    // Test 2: Prevent borrowing the same book twice
    @Test
    void testBorrowSameBookTwice() {

        borrowingService.borrowBook(member1, book1);

        BorrowingBookResult result =
                borrowingService.borrowBook(member1, book1);

        assertFalse(result.isSuccess());
        assertEquals(1, member1.borrowedBooksCount());
    }

    // Test 3: Prevent borrowing a book borrowed by another member
    @Test
    void testBorrowUnavailableBook() {

        borrowingService.borrowBook(member1, book1);

        BorrowingBookResult result =
                borrowingService.borrowBook(member2, book1);

        assertFalse(result.isSuccess());
        assertEquals(0, member2.borrowedBooksCount());
    }

    // Test 4: Prevent borrowing more than three books
    @Test
    void testBorrowingLimit() {

        borrowingService.borrowBook(member1, book1);
        borrowingService.borrowBook(member1, book2);
        borrowingService.borrowBook(member1, book3);

        BorrowingBookResult result =
                borrowingService.borrowBook(member1, book4);

        assertFalse(result.isSuccess());
        assertEquals(3, member1.borrowedBooksCount());
        assertTrue(book4.getIsAvailable());
    }

    // Test 5: Successfully return a borrowed book
    @Test
    void testReturnBorrowedBook() {

        borrowingService.borrowBook(member1, book1);

        BorrowingBookResult result =
                borrowingService.returnBook(member1, book1);

        assertTrue(result.isSuccess());
        assertTrue(book1.getIsAvailable());
        assertEquals(0, member1.borrowedBooksCount());
    }

    // Test 6: Prevent returning a book not borrowed by the member
    @Test
    void testReturnBookNotBorrowed() {

        BorrowingBookResult result =
                borrowingService.returnBook(member1, book1);

        assertFalse(result.isSuccess());
        assertTrue(book1.getIsAvailable());
        assertEquals(0, member1.borrowedBooksCount());
    }

    // Test 7: Prevent borrowing a null book
    @Test
    void testBorrowNullBook() {

        BorrowingBookResult result =
                borrowingService.borrowBook(member1, null);

        assertFalse(result.isSuccess());
    }

    // Test 8: Prevent returning a null book
    @Test
    void testReturnNullBook() {

        BorrowingBookResult result =
                borrowingService.returnBook(member1, null);

        assertFalse(result.isSuccess());
    }
}
