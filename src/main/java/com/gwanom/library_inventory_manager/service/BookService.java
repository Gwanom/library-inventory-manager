package com.gwanom.library_inventory_manager.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.gwanom.library_inventory_manager.data.entity.BookEntity;
import com.gwanom.library_inventory_manager.data.repository.BookRepository;
import com.gwanom.library_inventory_manager.web.model.Book;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        List<BookEntity> entities = this.bookRepository.findAll();
        List<Book> books = new ArrayList<>(entities.size());
        entities.forEach(e -> books.add(getBookFromEntity(e)));
        return books;
    }

    public Book getBookById(UUID id) {
        Optional<BookEntity> entity = this.bookRepository.findById(id);
        if (entity.isEmpty()) {
            return null;
        } else {
            return this.getBookFromEntity(entity.get());
        }
    }

    public Book addBook(Book book) {
        BookEntity entity = this.getBookEntityFromBook(book);
        entity = this.bookRepository.save(entity);
        return this.getBookFromEntity(entity);
    }

    public Book updateBook(Book book) {
        BookEntity entity = this.getBookEntityFromBook(book);
        entity = this.bookRepository.save(entity);
        return this.getBookFromEntity(entity);
    }

    public void deleteBook(UUID id) {
        this.bookRepository.deleteById(id);
    }

    private Book getBookFromEntity(BookEntity entity) {
        return new Book(entity.getBookId(), entity.getTitle(), entity.getAuthor(), entity.getIsbn());
    }

    private BookEntity getBookEntityFromBook(Book book) {
        return new BookEntity(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn());
    }
}
