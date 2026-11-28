package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab5.AudioBook;
import lab5.Book;
import lab5.EBook;
import lab5.Library;
import lab5.LibrarianController;
import lab5.Member;
import lab5.PaperBook;

class TestDifferentBookTypes {

    private Library library;
    private LibrarianController librarian;
    private Member member;

    @BeforeEach
    void setUp() {
        librarian = new LibrarianController();
        library = librarian.getLibrary();
        librarian.addMember("Alice");
        member = library.findMemberByName("Alice");
    }

    @Test
    void testAddDifferentBookTypes() {
        librarian.addPaperBook("Dune");
        librarian.addEBook("Java Programming");
        librarian.addAudioBook("The Hobbit");

        assertEquals(3, library.booksCount());
        assertTrue(library.findBookByTitle("Dune") instanceof PaperBook);
        assertTrue(library.findBookByTitle("Java Programming") instanceof EBook);
        assertTrue(library.findBookByTitle("The Hobbit") instanceof AudioBook);
    }

    @Test
    void testBorrowDifferentBookTypes() {
        librarian.addPaperBook("Dune");
        librarian.addEBook("Java Programming");
        librarian.addAudioBook("The Hobbit");

        Book paper = library.findBookByTitle("Dune");
        Book ebook = library.findBookByTitle("Java Programming");
        Book audio = library.findBookByTitle("The Hobbit");

        member.borrowBook(paper);
        member.borrowBook(ebook);
        member.borrowBook(audio);

        assertEquals(3, member.borrowedBooksCount());
        assertFalse(paper.getIsAvailable());
        assertFalse(ebook.getIsAvailable());
        assertFalse(audio.getIsAvailable());
    }

    @Test
    void testReturnDifferentBookTypes() {
        librarian.addPaperBook("Dune");
        librarian.addEBook("Java Programming");
        librarian.addAudioBook("The Hobbit");

        Book paper = library.findBookByTitle("Dune");
        Book ebook = library.findBookByTitle("Java Programming");
        Book audio = library.findBookByTitle("The Hobbit");

        member.borrowBook(paper);
        member.borrowBook(ebook);
        member.borrowBook(audio);

        member.returnBook(paper);
        member.returnBook(ebook);
        member.returnBook(audio);

        assertEquals(0, member.borrowedBooksCount());
        assertTrue(paper.getIsAvailable());
        assertTrue(ebook.getIsAvailable());
        assertTrue(audio.getIsAvailable());
    }

    @Test
    void testRemoveDifferentBookTypes() {
        librarian.addPaperBook("Dune");
        librarian.addEBook("Java Programming");
        librarian.addAudioBook("The Hobbit");

        assertEquals(3, library.booksCount());

        library.removeBook("Dune");
        library.removeBook("Java Programming");
        library.removeBook("The Hobbit");

        assertEquals(0, library.booksCount());
    }
}
