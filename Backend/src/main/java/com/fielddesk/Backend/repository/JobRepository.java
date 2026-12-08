package com.fielddesk.Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fielddesk.Backend.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}