package org.example.structural.service;

import java.util.List;
import org.example.structural.entity.Book;

public interface BookCatalog {
    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book addBook(Book book);

    Book updateBook(Long id, Book book);

    void deleteBook(Long id);
}
