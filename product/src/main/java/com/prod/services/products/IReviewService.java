package com.prod.services.products;

import com.prod.models.products.Review;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IReviewService {
    //create
    Review createReview(Review review);
    List<Review> createReviews(List<Review> reviews);
    //read
    Optional<Review> getReviewById(int id);
    List<Review> getReviewsByProductId(int productId);
    List<Review> getReviewsByUserId(int userId);
    List<Review> getReviewsByValueGreaterThan(int value);
    List<Review> getReviewsByValueLessThan(int value);
    List<Review> getReviewsByValueBetween(int min, int max);
    //delete
    void deleteReviewById(int id);
}
