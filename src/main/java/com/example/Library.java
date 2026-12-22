package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Книга не может быть null");
        }
        boolean exists = books.stream()
                .anyMatch(b -> b.getIsbn().equals(book.getIsbn()));
        if (exists) {
            throw new IllegalArgumentException("Книга с ISBN " + book.getIsbn() + " уже существует");
        }
        books.add(book);
    }

    public List<Book> findByAuthor(String author) {
        if (author == null || author.isBlank()) {
            return List.of();
        }
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void lendBook(String isbn) {
        Optional<Book> opt = books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst();
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("Книга с ISBN " + isbn + " не найдена");
        }
        Book book = opt.get();
        if (!book.isAvailable()) {
            throw new IllegalStateException("Книга '" + book.getTitle() + "' уже выдана");
        }
        book.setAvailable(false);
    }

    public void returnBook(String isbn) {
        Optional<Book> opt = books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst();
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("Книга с ISBN " + isbn + " не найдена");
        }
        Book book = opt.get();
        if (book.isAvailable()) {
            throw new IllegalStateException("Книга '" + book.getTitle() + "' не была выдана");
        }
        book.setAvailable(true);
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }
}