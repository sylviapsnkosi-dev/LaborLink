package com.laborlink.listing;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceListingRepository extends JpaRepository<ServiceListing, Long> {
    List<ServiceListing> findByActiveTrueOrderByCreatedAtDesc();
    List<ServiceListing> findByActiveTrueAndCategoryIgnoreCaseOrderByCreatedAtDesc(String category);
    List<ServiceListing> findByActiveTrueAndLocationContainingIgnoreCaseOrderByCreatedAtDesc(String location);
    List<ServiceListing> findByActiveTrueAndCategoryIgnoreCaseAndLocationContainingIgnoreCaseOrderByCreatedAtDesc(String category, String location);
}