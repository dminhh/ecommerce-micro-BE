package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.UserDTO;
import com.prod.facades.DTO.ReviewDTO;
import com.prod.facades.IReviewFacade;
import com.prod.models.products.Review;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/review")
public class ReviewController extends Controller<Review> {
    @Autowired
    private IReviewFacade reviewFacade;

    @Override
    public ResponseEntity<ResponseObject<List<Review>>> notOwners() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Review>>builder()
                        .message(NOT_OWNER)
                        .build()
        );
    }

    @Override
    public ResponseEntity<ResponseObject<List<Review>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Review>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<Review>> createReview(@RequestBody ReviewDTO data,
                                                               HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            if (userDTO == null) return userNotFound();
            return ResponseEntity.ok().body(
                    reviewFacade.createReview(data)
            );
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @PostMapping("/get")
    public ResponseEntity<ResponseObject<Review>> getReviewById(@RequestBody ReviewDTO data) {
        try {
            return ResponseEntity.ok().body(
                    reviewFacade.getReviewById(data)
            );
        } catch (Exception e) {
            return serverError(e);
        }
    }
    @PostMapping("/byProductId")
    public ResponseEntity<ResponseObject<List<Review>>> getAllReviewsByProductId(@RequestBody ReviewDTO data,
                                                                                 HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    reviewFacade.getAllReviewsByProductId(data)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @PostMapping("/byUserId")
    public ResponseEntity<ResponseObject<List<Review>>> getAllReviewsByUserId(@RequestBody ReviewDTO data,
                                                                              HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            if (userDTO == null) return ResponseEntity.badRequest().body(
                    ResponseObject.<List<Review>>builder()
                            .message(NOT_FOUND_USER)
                            .build()
            );
            return ResponseEntity.ok().body(
                    reviewFacade.getAllReviewsByUserId(data)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/greater")
    public ResponseEntity<ResponseObject<List<Review>>> getAllReviewsByValueGreaterThan(@RequestBody double value) {
        try {
            return ResponseEntity.ok().body(
                    reviewFacade.getAllReviewsByValueGreaterThan(value)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/lesser")
    public ResponseEntity<ResponseObject<List<Review>>> getAllReviewsByValueLesserThan(@RequestBody double value) {
        try {
            return ResponseEntity.ok().body(
                    reviewFacade.getAllReviewsByValueLessThan(value)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/between")
    public ResponseEntity<ResponseObject<List<Review>>> getAllReviewsByValueBetween(@RequestBody double min,
                                                                                       @RequestBody double max,
                                                                                       HttpServletRequest request) {
        try {
            return ResponseEntity.ok().body(
                    reviewFacade.getAllReviewsByValueBetween(min, max)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
}
