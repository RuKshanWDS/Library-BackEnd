package org.rukshan.service;

import org.rukshan.dto.Book;
import org.rukshan.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements  BookService{

    @Autowired
    BookRepository repository;

    @Override
    public void addBook(Book book) {
        repository.save(book);
    }

    @Override
    public List<Book> getBook() {
        return repository.findAll();
    }

    @Override
    public void deleteBook(String title) {
        repository.deleteById(title);
    }

}
