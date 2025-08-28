package com.gwanom.library_inventory_manager.web.api;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.gwanom.library_inventory_manager.service.BookService;
import com.gwanom.library_inventory_manager.web.model.Book;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/books")
public class BookApiController {
    private final BookService bookService;

    public BookApiController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll(){
        return this.bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable UUID id) {
        return this.bookService.getBookById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@RequestBody Book book){
        return this.bookService.addBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable UUID id, @RequestBody Book book) {
        return this.bookService.updateBook(book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable UUID id){
        this.bookService.deleteBook(id);
    }
    
}
