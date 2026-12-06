package com.laborlink.review;

import com.laborlink.request.JobRequest;
import com.laborlink.request.JobRequestRepository;
import com.laborlink.request.JobRequestStatus;
import com.laborlink.user.AppUser;
import com.laborlink.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class ReviewController {
    private final ReviewRepository reviews;
    private final JobRequestRepository requests;
    private final UserRepository users;

    public ReviewController(ReviewRepository reviews, JobRequestRepository requests, UserRepository users) {
        this.reviews = reviews;
        this.requests = requests;
        this.users = users;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse create(@Valid @RequestBody CreateReviewRequest body) {
        JobRequest request = requests.findById(body.jobRequestId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job request not found."));
        if (request.getStatus() != JobRequestStatus.COMPLETED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only completed jobs can be reviewed.");
        }
        if (!request.getHirer().getId().equals(body.hirerId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only the hirer who placed this request can review it.");
        }
        if (reviews.existsByJobRequestId(request.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This job request already has a review.");
        }
        AppUser worker = request.getListing().getWorker();
        Review review = new Review(request, worker, request.getHirer(), body.rating(), body.comment());
        return ReviewResponse.from(reviews.save(review));
    }

    @GetMapping("/worker/{workerId}")
    public List<ReviewResponse> byWorker(@PathVariable Long workerId) {
        return reviews.findByWorkerIdOrderByCreatedAtDesc(workerId).stream().map(ReviewResponse::from).toList();
    }
}