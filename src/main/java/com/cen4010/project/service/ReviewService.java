package com.cen4010.project.service;

import com.cen4010.project.model.Review;
import com.cen4010.project.model.Book;
import com.cen4010.project.model.User;
import com.cen4010.project.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public Review addReview(Book book, User user, Review review) {
        review.setBook(book);
        review.setUser(user);
        return reviewRepository.save(review);
    }
}