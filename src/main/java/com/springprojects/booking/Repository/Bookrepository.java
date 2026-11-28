package com.springprojects.booking.Repository;

import com.springprojects.booking.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface Bookrepository extends JpaRepository<Book, Integer> {

     Book findByTitle(String title);

}
