package com.jobms.job.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jobms.job.entity.external.Review;

@FeignClient(name = "REVIEW-SERVICE", url="${review-service.url}")
public interface ReviewClient {
    
    @GetMapping("/reviews")
    List<Review> getCompany(@RequestParam("companyId") Long companyId);
    
}
