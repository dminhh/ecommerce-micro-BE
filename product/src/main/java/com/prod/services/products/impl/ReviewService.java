package com.prod.services.products.impl;

import com.prod.JPARepositories.products.ReviewRepository;
import com.prod.models.products.Review;
import com.prod.services.products.IReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.products.ReviewRepository.Specs.*;

@Service
public class ReviewService implements IReviewService {
    @Autowired
    private ReviewRepository repository;

    @Override
    public Review createReview(Review review) {
        return repository.save(review);
    }

    @Override
    public List<Review> createReviews(List<Review> reviews) {
        return repository.saveAll(reviews);
    }

    @Override
    public Optional<Review> getReviewById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Review> getReviewsByProductId(int productId) {
        return repository.findAll(byProductId(productId));
    }

    @Override
    public List<Review> getReviewsByUserId(int userId) {
        return repository.findAll(byUserId(userId));
    }

    @Override
    public List<Review> getReviewsByValueGreaterThan(double value) {
        return repository.findAll(byValueGreaterThan(value));
    }

    @Override
    public List<Review> getReviewsByValueLessThan(double value) {
        return repository.findAll(byValueLessThan(value));
    }

    @Override
    public List<Review> getReviewsByValueBetween(double min, double max) {
        return repository.findAll(byValueInRange(min, max));
    }

    @Override
    public void deleteReviewById(int id) {
        repository.deleteById(id);
    }
}
