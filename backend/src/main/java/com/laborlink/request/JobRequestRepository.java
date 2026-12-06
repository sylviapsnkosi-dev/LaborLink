package com.laborlink.request;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRequestRepository extends JpaRepository<JobRequest, Long> {
    List<JobRequest> findByHirerIdOrderByCreatedAtDesc(Long hirerId);
    List<JobRequest> findByListingWorkerIdOrderByCreatedAtDesc(Long workerId);
}