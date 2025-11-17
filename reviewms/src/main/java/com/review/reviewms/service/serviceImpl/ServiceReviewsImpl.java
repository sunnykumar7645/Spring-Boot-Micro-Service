package com.review.reviewms.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.review.reviewms.entity.Review;
import com.review.reviewms.repository.ReviewRepo;
import com.review.reviewms.service.ServiceReview;

@Service
public class ServiceReviewsImpl implements ServiceReview {
      private ReviewRepo reviewRepo;

      public ServiceReviewsImpl(ReviewRepo reviewRepo) {
            this.reviewRepo = reviewRepo;
      }

      @Override
      public List<Review> getAllReview(Long companyId) {
            List<Review> reviews = reviewRepo.findByCompanyId(companyId);
            return reviews;
      }

      @Override
      public Review addReview(Long companyId, Review review) {
            if (companyId != null && review != null) {
                  review.setCompanyId(companyId);
                  return reviewRepo.save(review);
            }
            return null;
      }

      @Override
      public Review getReview(Long reviewId) {
            return reviewRepo.findById(reviewId).orElse(null);
      }

      @Override
      public Review updateReview(Long reviewId, Review updateReview) {
            Review review = reviewRepo.findById(reviewId).orElse(null);
            if (review != null) {
                  review.setTitle(updateReview.getTitle());
                  review.setDescription(updateReview.getDescription());
                  review.setRating(updateReview.getRating());
                  review.setCompanyId(updateReview.getCompanyId());
                  return reviewRepo.save(review);
            }
            return null;
      }

      @Override
      public boolean deleteReview(Long reviewId) {
            Review review = reviewRepo.findById(reviewId).orElse(null);
            if (review != null) {
                  reviewRepo.delete(review);
                  return true;
            } else {
                  return false;
            }
      }

}
