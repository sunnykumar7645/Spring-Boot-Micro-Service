package com.jobms.job.service;

import java.util.List;

import com.jobms.job.dto.JobDTO;
import com.jobms.job.entity.Job;

public interface JobService {
      List<JobDTO> findAllJobs();

      Job createJob(Job job);

      JobDTO getJobById(Long id);

      Boolean deleteJobById(Long id);

      Boolean updateJob(Long id, Job updatedJob);
}
