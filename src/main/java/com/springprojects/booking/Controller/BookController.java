package com.springprojects.booking.Controller;


import com.springprojects.booking.Entity.Book;
import com.springprojects.booking.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books/v1")
public class BookController {
    // Constructor Injection
    @Autowired
   private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    private ResponseEntity<Book> addBook(@RequestBody Book book){
       Book savedBook=  bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }
    @GetMapping("/getBookByname/{title}")
    private ResponseEntity<Book> getBookByName(@PathVariable String title){
      Book getBook=  bookService.getBookbyName(title);
      return ResponseEntity.ok(getBook);
    }
    @PostMapping("/updateBook")
    private ResponseEntity<Book> updateBook(@RequestBody Book book){
        Book updatedBook = bookService.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }
    @DeleteMapping("/deleteBook/{id}")
    private ResponseEntity<String> deleteBook(@PathVariable Integer id){
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }
}
