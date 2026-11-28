package com.springprojects.booking.Service;

import com.springprojects.booking.Entity.Book;
import com.springprojects.booking.Repository.Bookrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    // field injection
    @Autowired
    Bookrepository bookrepository;
    public Book addBook(Book book) {
        return bookrepository.save(book);
    }

    public Book getBookbyName(String title) {
        return bookrepository.findByTitle(title);
    }

    public Book updateBook(Book book) {
        return bookrepository.save(book);
    }
    public void deleteBook(Integer id) {
        bookrepository.deleteById(id);
    }
}
