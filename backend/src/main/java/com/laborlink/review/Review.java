package com.laborlink.review;

import com.laborlink.request.JobRequest;
import com.laborlink.user.AppUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.Instant;

@Entity
@Table(name = "reviews", uniqueConstraints = @UniqueConstraint(columnNames = "job_request_id"))
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "job_request_id", nullable = false, unique = true)
    private JobRequest jobRequest;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "worker_id", nullable = false)
    private AppUser worker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hirer_id", nullable = false)
    private AppUser hirer;

    @Min(1) @Max(5)
    @Column(nullable = false)
    private int rating;

    @Size(max = 1000)
    @Column(length = 1000)
    private String comment;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Review() {}

    public Review(JobRequest jobRequest, AppUser worker, AppUser hirer, int rating, String comment) {
        this.jobRequest = jobRequest;
        this.worker = worker;
        this.hirer = hirer;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getId() { return id; }
    public JobRequest getJobRequest() { return jobRequest; }
    public AppUser getWorker() { return worker; }
    public AppUser getHirer() { return hirer; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public Instant getCreatedAt() { return createdAt; }
}