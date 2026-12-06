package com.laborlink.review;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsByJobRequestId(Long jobRequestId);
    List<Review> findByWorkerIdOrderByCreatedAtDesc(Long workerId);
}