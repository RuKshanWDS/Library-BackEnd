package org.rukshan.controller;

import org.rukshan.dto.Book;
import org.rukshan.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class BookController {

    @Autowired
    BookService service;

    @PostMapping ("/add-data")
    public void addBook(@RequestBody Book book) {
        service.addBook(book);
    }

    @GetMapping("/get-data")
    public List<Book> getBook() {
        return service.getBook();
    }

    @DeleteMapping("/{title}")
    public ResponseEntity<Void> deleteBook(@PathVariable String title) {
        service.deleteBook(title);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
