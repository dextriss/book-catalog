package com.example;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("978-3-16-148410-0", "Java. Полное руководство", "Герберт Шилдт"));
        library.addBook(new Book("978-5-17-123456-7", "Чистый код", "Роберт Мартин"));

        System.out.println("Поиск по автору 'Шилдт': " + library.findByAuthor("Шилдт"));

        library.lendBook("978-3-16-148410-0");
        System.out.println("Книга выдана. Доступна? " + library.getBooks().get(0).isAvailable());

        try {
            library.lendBook("978-3-16-148410-0");
        } catch (IllegalStateException e) {
            System.out.println("Ошибка повторной выдачи: " + e.getMessage());
        }

        library.returnBook("978-3-16-148410-0");
        System.out.println("Книга возвращена. Доступна? " + library.getBooks().get(0).isAvailable());

        System.out.println("Поиск по автору 'Неизвестный': " + library.findByAuthor("Неизвестный"));
    }
}