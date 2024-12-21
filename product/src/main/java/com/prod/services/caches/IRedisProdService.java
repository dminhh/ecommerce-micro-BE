package com.prod.services.caches;

import com.prod.DTO.AccountDTO;
import com.prod.DTO.UserDTO;
import com.prod.models.products.Review;
import org.springframework.stereotype.Service;

@Service
public interface IRedisProdService {
    AccountDTO getAccount(int accountId);
    UserDTO getUserByAccount(int accountId);
    Review getReviewByUserIdAndProductId(int userId, int productId);
    void pushReview(Review review);
}
