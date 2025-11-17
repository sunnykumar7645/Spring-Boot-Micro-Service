package com.jobms.job.mapper;


import java.util.List;

import com.jobms.job.dto.JobDTO;
import com.jobms.job.entity.Job;
import com.jobms.job.entity.external.Company;
import com.jobms.job.entity.external.Review;

public class JobMapper {
    
    public static JobDTO mapTojobDTO(Job job, Company company, List<Review> reviews){
        JobDTO jobDTO = new JobDTO();
        jobDTO.setId(job.getId());
        jobDTO.setTitle(job.getTitle());
        jobDTO.setDescription(job.getDescription());
        jobDTO.setLocation(job.getLocation());
        jobDTO.setMaxSalary(job.getMaxSalary());
        jobDTO.setMinSalary(job.getMinSalary());
        jobDTO.setCompany(company);
        jobDTO.setReview(reviews);

        return jobDTO;

    }
}
