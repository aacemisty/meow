package com.cen4010.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cen4010.project.model.Book;
import com.cen4010.project.repository.BookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {
   
    private final BookRepository bookRepository;

    public Book addBook(Book book) {
        
        if (book.getName() == null || book.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Book name cannot be null or empty");
        }
        return bookRepository.save(book);
    }   

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book with ID " + id + " does not exist");
        }
        bookRepository.deleteById(id);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> getBooksByGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be null or empty");
        }
        return bookRepository.findByGenreIgnoreCase(genre);
    }
    
    public List<Book> getBooksByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        return bookRepository.findByAuthorIgnoreCase(author);
    }
    public List<Book> getBooksByPublisher(String publisher){
        if (publisher == null || publisher.trim().isEmpty()){
            throw new IllegalArgumentException("Publisher cannot be null or empty");
        }
        return bookRepository.findByPublisher(publisher);
    }
    public List<Book> getBooksByRating(double rating) {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }
        return bookRepository.findByRatingGreaterThanEqual(rating);
    }
    public List<Book> getBestSellers() {
        if (bookRepository.count() == 0) {
            throw new IllegalStateException("No books available to determine best sellers");
        }
        return bookRepository.findTop10ByOrderByCopiesSoldDesc();
    }
    public Book getById(Long id){
        return bookRepository.findById(id).orElseThrow(() -> 
        new IllegalArgumentException("Book with ID " + id + " not found"));
    }

 


}
