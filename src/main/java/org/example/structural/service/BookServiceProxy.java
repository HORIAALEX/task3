package org.example.structural.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.structural.entity.Book;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Primary
@RequiredArgsConstructor
public class BookServiceProxy implements BookCatalog {
    private final BookService bookService;

    @Override
    public List<Book> getAllBooks() {
        log.info("Proxy: retrieving all books");
        return bookService.getAllBooks();
    }

    @Override
    public Book getBookById(Long id) {
        log.info("Proxy: retrieving book {}", id);
        return bookService.getBookById(id);
    }

    @Override
    public Book addBook(Book book) {
        log.info("Proxy: adding book {}", book.getTitle());
        return bookService.addBook(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        log.info("Proxy: updating book {}", id);
        return bookService.updateBook(id, book);
    }

    @Override
    public void deleteBook(Long id) {
        log.info("Proxy: deleting book {}", id);
        bookService.deleteBook(id);
    }
}
