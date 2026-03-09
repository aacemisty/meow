package com.cen4010.project.repository;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cen4010.project.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
   
  
    List<Book> findByNameIgnoreCase(String name, Sort sort);
    List<Book> findByGenreIgnoreCase(String genre);
    List<Book> findByAuthorIgnoreCase(String author);
    List<Book> findById(int id);
    List<Book> findByPublisher(String publisher);
    List<Book> findTop10ByOrderByRatingDesc();
    List<Book> findTop10ByOrderByCopiesSoldDesc();
    List<Book> findByRatingGreaterThanEqual(double rating);


 
}
