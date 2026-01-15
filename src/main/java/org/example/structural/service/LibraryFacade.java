package org.example.structural.service;

import java.util.List;
import java.util.stream.Collectors;
import org.example.structural.dto.BookDto;
import org.example.structural.entity.Book;
import org.example.structural.utils.BookMapper;
import org.springframework.stereotype.Component;

@Component
public class LibraryFacade {
    private final BookCatalog bookCatalog;

    public LibraryFacade(BookCatalog bookCatalog) {
        this.bookCatalog = bookCatalog;
    }

    public BookDto addBook(Book book) {
        return BookMapper.toDTO(bookCatalog.addBook(book));
    }

    public List<BookDto> getAllBooks() {
        return bookCatalog.getAllBooks().stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BookDto getBookById(Long id) {
        return BookMapper.toDTO(bookCatalog.getBookById(id));
    }

    public BookDto updateBook(Long id, Book book) {
        return BookMapper.toDTO(bookCatalog.updateBook(id, book));
    }

    public void deleteBook(Long id) {
        bookCatalog.deleteBook(id);
    }

    public List<BookDto> getFeaturedBooks() {
        return bookCatalog.getAllBooks().stream()
                .map(book -> {
                    BookDecorator decorated = new FeaturedBookDecorator(book);
                    BookDto dto = BookMapper.toDTO(book);
                    dto.setPrice(decorated.getPrice());
                    dto.setDescription(decorated.getDescription());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
