package com.laborlink.request;

import com.laborlink.listing.ServiceListing;
import com.laborlink.listing.ServiceListingRepository;
import com.laborlink.user.AccountRole;
import com.laborlink.user.AppUser;
import com.laborlink.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/job-requests")
@CrossOrigin(origins = "http://localhost:5173")
public class JobRequestController {
    private final JobRequestRepository requests;
    private final ServiceListingRepository listings;
    private final UserRepository users;

    public JobRequestController(JobRequestRepository requests, ServiceListingRepository listings, UserRepository users) {
        this.requests = requests;
        this.listings = listings;
        this.users = users;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobRequestResponse create(@Valid @RequestBody CreateJobRequest body) {
        ServiceListing listing = listings.findById(body.listingId()).filter(ServiceListing::isActive)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Active service listing not found."));
        AppUser hirer = users.findById(body.hirerId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Hirer account not found."));
        if (hirer.getRole() != AccountRole.HIRER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only hirer accounts can request a service.");
        }
        JobRequest saved = requests.save(new JobRequest(listing, hirer, body.message().trim()));
        return JobRequestResponse.from(saved);
    }

    @GetMapping("/hirer/{hirerId}")
    public List<JobRequestResponse> byHirer(@PathVariable Long hirerId) {
        return requests.findByHirerIdOrderByCreatedAtDesc(hirerId).stream().map(JobRequestResponse::from).toList();
    }

    @GetMapping("/worker/{workerId}")
    public List<JobRequestResponse> byWorker(@PathVariable Long workerId) {
        return requests.findByListingWorkerIdOrderByCreatedAtDesc(workerId).stream().map(JobRequestResponse::from).toList();
    }
}