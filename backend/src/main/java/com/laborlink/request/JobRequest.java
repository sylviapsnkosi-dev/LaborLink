package com.laborlink.request;

import com.laborlink.listing.ServiceListing;
import com.laborlink.user.AppUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;

@Entity
@Table(name = "job_requests")
public class JobRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "listing_id", nullable = false)
    private ServiceListing listing;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hirer_id", nullable = false)
    private AppUser hirer;

    @NotBlank
    @Size(max = 1500)
    @Column(nullable = false, length = 1500)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobRequestStatus status = JobRequestStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected JobRequest() {}

    public JobRequest(ServiceListing listing, AppUser hirer, String message) {
        this.listing = listing;
        this.hirer = hirer;
        this.message = message;
    }

    public Long getId() { return id; }
    public ServiceListing getListing() { return listing; }
    public AppUser getHirer() { return hirer; }
    public String getMessage() { return message; }
    public JobRequestStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public void setStatus(JobRequestStatus status) { this.status = status; }
}