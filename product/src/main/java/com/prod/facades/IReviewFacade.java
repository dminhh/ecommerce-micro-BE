package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.ReviewDTO;
import com.prod.models.products.Review;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


@Service
public interface IReviewFacade {
    ResponseObject<Review> createReview(ReviewDTO review);
    ResponseObject<Review> getReviewById(ReviewDTO reviewDTO);
    ResponseObject<Page<Review>> getAllReviewsByProductId(ReviewDTO reviewDTO, int page, int size, String sortField, String sortDirect);
    ResponseObject<Page<Review>> getAllReviewsByUserId(ReviewDTO reviewDTO, int page, int size, String sortField, String sortDirect);
    ResponseObject<Page<Review>> getAllReviewsByValueGreaterThan(double value, int page, int size, String sortField, String sortDirect);
    ResponseObject<Page<Review>> getAllReviewsByValueLessThan(double value, int page, int size, String sortField, String sortDirect);
    ResponseObject<Page<Review>> getAllReviewsByValueBetween(double min, double max, int page, int size, String sortField, String sortDirect);

}
