package com.jobms.job.controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.jobms.job.dto.JobDTO;
import com.jobms.job.entity.Job;
import com.jobms.job.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {

      private JobService jobService;
      

      public JobController(JobService jobService) {
            this.jobService = jobService;
      }

      @GetMapping
      public ResponseEntity<List<JobDTO>> findAll() {
            return ResponseEntity.ok(jobService.findAllJobs());
      }

      @PostMapping
      public ResponseEntity<Job> createJobs(@RequestBody Job job) {
            return ResponseEntity.accepted().body(jobService.createJob(job));
      }

      @GetMapping("/{id}")
      public ResponseEntity<JobDTO> findOneJob(@PathVariable Long id) {
            JobDTO jobWithCompanyDTO = jobService.getJobById(id);
            if (jobWithCompanyDTO != null) {
                  return new ResponseEntity<>(jobWithCompanyDTO, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }

      @DeleteMapping("/{id}")
      public ResponseEntity<String> deleteOneJob(@PathVariable Long id) {
            boolean delJob = jobService.deleteJobById(id);
            if (delJob) {
                  return new ResponseEntity<>("Job deleted successfully... ", HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }

      @PutMapping("/{id}")
      public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updateJob) {
            boolean updatejob = jobService.updateJob(id, updateJob);
            if (updatejob) {
                  return new ResponseEntity<>("data has been updated sucessfully...", HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }

}
