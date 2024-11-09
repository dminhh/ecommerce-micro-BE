package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.models.products.Review;
import org.springframework.stereotype.Service;

@Service
public interface IReviewFacade {
    ResponseObject<Review> createReview(Review review);
}
