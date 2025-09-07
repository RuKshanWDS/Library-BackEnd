package org.rukshan.service;

import org.rukshan.dto.Book;

import java.util.List;

public interface BookService {

    void addBook(Book book);
    List<Book> getBook();
    void deleteBook(String title);

}
