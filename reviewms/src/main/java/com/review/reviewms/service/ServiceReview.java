package com.review.reviewms.service;

import java.util.List;

import com.review.reviewms.entity.Review;

public interface ServiceReview {
      List<Review> getAllReview(Long companyId);

      Review addReview(Long companyId, Review review);

      Review getReview(Long reviewId);

      Review updateReview(Long reviewId, Review review);

      boolean deleteReview(Long reviewId);

}
