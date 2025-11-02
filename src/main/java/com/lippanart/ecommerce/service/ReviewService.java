package com.lippanart.ecommerce.service;

import com.lippanart.ecommerce.model.Review;
import com.lippanart.ecommerce.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {
    
    private final ReviewRepository reviewRepository;
    
    public Review createReview(Review review) {
        if (reviewRepository.existsByProductIdAndUserId(
                review.getProduct().getId(), 
                review.getUser().getId())) {
            throw new RuntimeException("You have already reviewed this product");
        }
        return reviewRepository.save(review);
    }
    
    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }
    
    public List<Review> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
    }
    
    public List<Review> getReviewsByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }
    
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}
