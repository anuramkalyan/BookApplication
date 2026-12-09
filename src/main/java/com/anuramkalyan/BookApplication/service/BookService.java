package com.anuramkalyan.BookApplication.service;

import com.anuramkalyan.BookApplication.model.Book;
import com.anuramkalyan.BookApplication.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    BookRepository bookRepository;

    @Autowired
    BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        List<Book> books = bookRepository.findAll();
        return books;
    }

    public Book save(Book book) {
        Book savedBook = bookRepository.save(book);
        return savedBook;
    }
}
