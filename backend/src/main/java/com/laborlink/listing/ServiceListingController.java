package com.laborlink.listing;

import com.laborlink.user.AccountRole;
import com.laborlink.user.AppUser;
import com.laborlink.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/listings")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class ServiceListingController {
    private final ServiceListingRepository listings;
    private final UserRepository users;

    public ServiceListingController(ServiceListingRepository listings, UserRepository users) {
        this.listings = listings;
        this.users = users;
    }

    @GetMapping
    public List<ListingResponse> search(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String location
    ) {
        boolean hasCategory = category != null && !category.isBlank();
        boolean hasLocation = location != null && !location.isBlank();
        List<ServiceListing> results;
        if (hasCategory && hasLocation) {
            results = listings.findByActiveTrueAndCategoryIgnoreCaseAndLocationContainingIgnoreCaseOrderByCreatedAtDesc(category.trim(), location.trim());
        } else if (hasCategory) {
            results = listings.findByActiveTrueAndCategoryIgnoreCaseOrderByCreatedAtDesc(category.trim());
        } else if (hasLocation) {
            results = listings.findByActiveTrueAndLocationContainingIgnoreCaseOrderByCreatedAtDesc(location.trim());
        } else {
            results = listings.findByActiveTrueOrderByCreatedAtDesc();
        }
        return results.stream().map(ListingResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ListingResponse getById(@PathVariable Long id) {
        return listings.findById(id).filter(ServiceListing::isActive).map(ListingResponse::from)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Service listing not found."));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ListingResponse create(@Valid @RequestBody CreateListingRequest request) {
        AppUser worker = users.findById(request.workerId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Worker account not found."));
        if (worker.getRole() != AccountRole.WORKER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only worker accounts can publish services.");
        }
        ServiceListing listing = new ServiceListing(worker, request.title().trim(), request.category().trim(),
            request.description().trim(), request.startingPrice(), request.location().trim());
        return ListingResponse.from(listings.save(listing));
    }
}