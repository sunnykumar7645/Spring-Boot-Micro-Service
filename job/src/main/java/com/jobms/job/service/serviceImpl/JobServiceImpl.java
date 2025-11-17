package com.jobms.job.service.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.jobms.job.client.CompanyClient;
import com.jobms.job.client.ReviewClient;
import com.jobms.job.dto.JobDTO;
import com.jobms.job.entity.Job;
import com.jobms.job.entity.external.Company;
import com.jobms.job.entity.external.Review;
import com.jobms.job.mapper.JobMapper;
import com.jobms.job.repository.JobRepo;
import com.jobms.job.service.JobService;


@Service
public class JobServiceImpl implements JobService {

      private JobRepo jobRepo;
      private CompanyClient companyClient;
      private ReviewClient reviewClient;
      int attempt = 0;
      @Autowired
      RestTemplate restTemplate;

      public JobServiceImpl(JobRepo jobRepo, CompanyClient companyClient, ReviewClient reviewClient) {
            this.jobRepo = jobRepo;
            this.companyClient = companyClient;
            this.reviewClient = reviewClient;
      }
    
     
      private JobDTO convertToDto(Job job){
            // JobWithCompanyDTO jobWithCompanyDTOs = new JobWithCompanyDTO();
            // jobWithCompanyDTOs.setJob(job);
            // the below code is written for restTemplate
            // Company company = restTemplate.getForObject("http://COMPANY-SERVICE:8081/companies/" + job.getCompanyId(), Company.class);
            Company company = companyClient.getCompany(job.getCompanyId());
            

            // ResponseEntity<List<Review>> reviewResponse = restTemplate.exchange("http://REVIEW-SERVICE:8083/reviews?companyId=" + job.getCompanyId(), HttpMethod.GET, null, new ParameterizedTypeReference<List<Review>>() {
            // });
            // List<Review> reviews = reviewResponse.getBody();

            List<Review> reviews = reviewClient.getCompany(job.getCompanyId());


            JobDTO jobWithCompanyDTO =  JobMapper.mapTojobDTO(job, company, reviews);
            // jobWithCompanyDTOs.setCompany(company);

            return jobWithCompanyDTO;

      }
     
     
      
      @Override
      // This method is basically for resilieane4j circuitbreaker it works on below method
      // @CircuitBreaker(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
      // This is for retry for internal server to recover in internal failure
      // @Retry(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
      @RateLimiter(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
      public List<JobDTO> findAllJobs() {
            System.out.println("Attempt" + ++attempt);
            List<Job> jobs = jobRepo.findAll();
            // List<JobWithCompanyDTO>  jobWithCompanyDTOs = new ArrayList<>();
            // we are using the better version of resttemplate
            // RestTemplate restTemplate = new RestTemplate();
            // for(Job job : jobs){
            //       JobWithCompanyDTO jobWithCompanyDTO = new JobWithCompanyDTO();
            //       jobWithCompanyDTO.setJob(job);
            //       Company company = restTemplate.getForObject("http://COMPANY-SERVICE:8081/companies/" + job.getCompanyId(), Company.class);
            //       jobWithCompanyDTO.setCompany(company);
            //       jobWithCompanyDTOs.add(jobWithCompanyDTO);

            // }
            // return jobWithCompanyDTOs;
            return jobs.stream().map(this::convertToDto).collect(Collectors.toList());
      }

      public List<String> companyBreakerFallback(Exception e){
            List<String> list = new ArrayList<>();
            list.add("dummy List");
            return list;
      }

      @Override
      public Job createJob(Job job) {
            return jobRepo.save(job);
      }

      @Override
      public JobDTO getJobById(Long id) {
            Job job = jobRepo.findById(id).orElse(null);
            return convertToDto(job);
      }

      @Override
      public Boolean deleteJobById(Long id) {
            try {
                  jobRepo.deleteById(id);
                  return true;
            } catch (Exception e) {
                  return false;
            }
      }

      @Override
      public Boolean updateJob(Long id, Job updatedJob) {
            Optional<Job> jobOptional = jobRepo.findById(id);
            if (jobOptional.isPresent()) {
                  Job job = jobOptional.get();
                  job.setId(id);
                  job.setTitle(updatedJob.getTitle());
                  job.setDescription(updatedJob.getDescription());
                  job.setMinSalary(updatedJob.getMinSalary());
                  job.setMaxSalary(updatedJob.getMaxSalary());
                  job.setLocation(updatedJob.getLocation());
                  jobRepo.save(job);
                  return true;
            }
            return false;
      }
}
