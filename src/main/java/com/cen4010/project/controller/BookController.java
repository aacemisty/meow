package com.cen4010.project.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import com.cen4010.project.service.ReviewService;
import com.cen4010.project.service.UserService;
import com.cen4010.project.service.BookService;
import com.cen4010.project.exception.UserNotFoundException;
import com.cen4010.project.model.Book;
import com.cen4010.project.model.Review;
import com.cen4010.project.model.User;
import com.cen4010.project.repository.ReviewRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    private final UserService userService;
    private final ReviewService reviewService;
    private final ReviewRepository reviewRepository;


    public BookController(BookService bookService, 
                      UserService userService, 
                      ReviewService reviewService,
                      ReviewRepository reviewRepository) {
    this.bookService = bookService;
    this.userService = userService;
    this.reviewService = reviewService;
    this.reviewRepository = reviewRepository;

}

     @GetMapping("/best-sellers")
    public ResponseEntity<List<Book>> getBestSellers() {
        List<Book> books = bookService.getBestSellers();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }
   
      @PostMapping
    public ResponseEntity<String> addBook(@RequestBody Book book) {
        bookService.addBook(book);
        return new ResponseEntity<>("Book added: " + book.getName(), HttpStatus.CREATED);
    }

     @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

      @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Book>> getBooksByGenre(@PathVariable String genre) {
        List<Book> books = bookService.getBooksByGenre(genre);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

      @GetMapping("/author/{author}")
    public ResponseEntity<List<Book>> getBooksByAuthor(@PathVariable String author) {
        List<Book> books = bookService.getBooksByAuthor(author);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }   

    @GetMapping("/publisher/{publisher}")
    public ResponseEntity<List<Book>> getBooksByPublisher(@PathVariable String publisher){
        List<Book> books = bookService.getBooksByPublisher(publisher);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

      
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<Book>> getBooksByRating(@PathVariable double rating) {
        List<Book> books = bookService.getBooksByRating(rating);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

      

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return new ResponseEntity<>("Book deleted with ID: " + id, HttpStatus.OK);
    }

    @PostMapping("/{bookId}/reviews")
    public ResponseEntity<String> addReview(
        @PathVariable Long bookId, 
        @RequestParam Long userId, 
        @RequestBody Review review) {

        Book book = bookService.getById(bookId); 

        User user = userService.findById(userId)
        .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));

        reviewService.addReview(book, user, review);

        return new ResponseEntity<>("Review submitted successfully for: " + book.getName(), HttpStatus.CREATED);
}
    @GetMapping("/{bookId}/reviews")
    public ResponseEntity<List<Review>> getBookReviews(@PathVariable Long bookId) {
        List<Review> reviews = reviewRepository.findByBookId(bookId);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }


}
