package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
        library.addBook(new Book("111", "Книга А", "Автор 1"));
        library.addBook(new Book("222", "Книга Б", "Автор 2"));
    }

    @Test
    void testAddBook() {
        library.addBook(new Book("333", "Книга В", "Автор 3"));
        assertEquals(3, library.getBooks().size());
    }

    @Test
    void testAddDuplicateIsbn() {
        assertThrows(IllegalArgumentException.class,
                () -> library.addBook(new Book("111", "Дубликат", "Автор")));
    }

    @Test
    void testFindByAuthor() {
        var result = library.findByAuthor("Автор 1");
        assertEquals(1, result.size());
        assertEquals("Книга А", result.get(0).getTitle());
    }

    @Test
    void testFindByAuthorNoResults() {
        var result = library.findByAuthor("Неизвестный");
        assertTrue(result.isEmpty());
    }

    @Test
    void testLendBook() {
        library.lendBook("111");
        assertFalse(library.getBooks().stream()
                .filter(b -> b.getIsbn().equals("111"))
                .findFirst().get().isAvailable());
    }

    @Test
    void testLendAlreadyLentBook() {
        library.lendBook("111");
        assertThrows(IllegalStateException.class, () -> library.lendBook("111"));
    }

    @Test
    void testLendNonExistentBook() {
        assertThrows(IllegalArgumentException.class, () -> library.lendBook("999"));
    }

    @Test
    void testReturnBook() {
        library.lendBook("111");
        library.returnBook("111");
        assertTrue(library.getBooks().stream()
                .filter(b -> b.getIsbn().equals("111"))
                .findFirst().get().isAvailable());
    }

    @Test
    void testReturnBookNotLent() {
        assertThrows(IllegalStateException.class, () -> library.returnBook("111"));
    }
}