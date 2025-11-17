package com.review.reviewms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.review.reviewms.entity.Review;
import com.review.reviewms.messesing.ReviewMessageProducer;
import com.review.reviewms.service.ServiceReview;

@RestController
@RequestMapping("/reviews")
public class ReviewController {
      private ServiceReview serviceReview;
      private ReviewMessageProducer reviewMessageProducer;

      public ReviewController(ServiceReview serviceReview, ReviewMessageProducer reviewMessageProducer) {
            this.serviceReview = serviceReview;
            this.reviewMessageProducer = reviewMessageProducer;
      }

      @GetMapping
      public ResponseEntity<List<Review>> getAllReviews(@RequestParam Long companyId) {
            return new ResponseEntity<>(serviceReview.getAllReview(companyId), HttpStatus.OK);
      }

      @PostMapping
      public ResponseEntity<Review> addReviews(@RequestParam Long companyId, @RequestBody Review review) {
            Review r1 = serviceReview.addReview(companyId, review);
            reviewMessageProducer.sendMessage(r1);
            return new ResponseEntity<>(r1, HttpStatus.OK);
      }

      @GetMapping("/{reviewId}")
      public ResponseEntity<Review> getReviews(@PathVariable Long reviewId) {
            return new ResponseEntity<>(serviceReview.getReview(reviewId), HttpStatus.OK);
      }

      @PutMapping("/{reviewId}")
      public ResponseEntity<Review> updateReviews(@PathVariable Long reviewId, @RequestBody Review review) {
            return new ResponseEntity<>(serviceReview.updateReview(reviewId, review), HttpStatus.OK);
      }

      @DeleteMapping("/{reviewId}")
      public ResponseEntity<String> deleteReviews(@PathVariable Long reviewId) {
            boolean deleteReview = serviceReview.deleteReview(reviewId);
            if (deleteReview) {
                  return new ResponseEntity<>("Review deleted Successfully...", HttpStatus.OK);
            }
            return new ResponseEntity<>("Review data not found...", HttpStatus.NOT_FOUND);
      }


      @GetMapping("/averageRating")
      public Double getAverageReview(@RequestParam Long companyId){
            List<Review> lReviews = serviceReview.getAllReview(companyId);
            return lReviews.stream().mapToDouble(Review::getRating).average().orElse(0.0);

      }
}
