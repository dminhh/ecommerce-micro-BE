package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.ReviewDTO;
import com.prod.models.products.Review;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IReviewFacade {
    ResponseObject<Review> createReview(ReviewDTO review);
    ResponseObject<Review> getReviewById(ReviewDTO reviewDTO);
    ResponseObject<List<Review>> getAllReviewsByProductId(ReviewDTO reviewDTO);
    ResponseObject<List<Review>> getAllReviewsByUserId(ReviewDTO reviewDTO);
    ResponseObject<List<Review>> getAllReviewsByValueGreaterThan(double value);
    ResponseObject<List<Review>> getAllReviewsByValueLessThan(double value);
    ResponseObject<List<Review>> getAllReviewsByValueBetween(double min, double max);

}
