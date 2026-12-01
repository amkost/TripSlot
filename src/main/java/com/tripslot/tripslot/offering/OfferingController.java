package com.tripslot.tripslot.offering;

import com.tripslot.tripslot.common.PageResponse;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class OfferingController {
    private final OfferingService service;
    public OfferingController(OfferingService service) {  // the constructor
        this.service = service;
    }


    @GetMapping("/api/offerings")
    public PageResponse<OfferingResponse> getOfferings(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @PageableDefault(sort = "id")
            @ParameterObject Pageable pageable) {
        return service.search(location, category, minPrice, maxPrice, pageable);
    }

    @PostMapping("/api/offerings")
    @ResponseStatus(HttpStatus.CREATED)
    public OfferingResponse createOffering(@Valid @RequestBody OfferingRequest input) {
        return service.create(input);
    }

    @GetMapping("/api/offerings/{id}")
    public OfferingResponse getOffering(@PathVariable long id) {
        return service.findById(id);
    }

    @PutMapping("/api/offerings/{id}")
    public OfferingResponse updateOffering(@PathVariable long id, @Valid @RequestBody OfferingRequest updatedOfferingRequest){
        return service.update(id, updatedOfferingRequest);
    }

    @DeleteMapping("/api/offerings/{id}")
    public OfferingResponse deactivateOffering(@PathVariable long id) {
        return service.deactivate(id);
    }

}
