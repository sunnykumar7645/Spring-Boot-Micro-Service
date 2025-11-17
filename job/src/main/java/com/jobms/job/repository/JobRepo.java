package com.jobms.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobms.job.entity.Job;

@Repository
public interface JobRepo extends JpaRepository<Job, Long> {
}
