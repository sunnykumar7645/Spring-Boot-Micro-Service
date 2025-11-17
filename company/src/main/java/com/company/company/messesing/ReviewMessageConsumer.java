package com.company.company.messesing;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.company.company.dto.ReviewMessage;
import com.company.company.service.CompanyService;


@Service
public class ReviewMessageConsumer {
    
    private final CompanyService companyService;

    public ReviewMessageConsumer(CompanyService companyService) {
        this.companyService = companyService;
    }
    @RabbitListener(queues = "companyRatingQueue")
    public void consumeMessage(ReviewMessage reviewMessage){
        // try {
            companyService.updateCompanyRating(reviewMessage);
        // } catch (Exception e) {
        //     System.out.println(e);
        // }
    }
}
