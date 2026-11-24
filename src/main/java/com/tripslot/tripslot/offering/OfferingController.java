package com.tripslot.tripslot.offering;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class OfferingController {
    private final OfferingService service;
    public OfferingController(OfferingService service) {  // the constructor
        this.service = service;
    }


    @GetMapping("/api/offerings")
    public List<Offering> getOfferings() {
        return service.findAll();
    }

    @PostMapping("/api/offerings")
    @ResponseStatus(HttpStatus.CREATED)
    public Offering createOffering(@Valid @RequestBody OfferingRequest input) {
        return service.create(input);
    }

    @GetMapping("/api/offerings/{id}")
    public Offering getOffering(@PathVariable long id) {
        return service.findById(id);   // always a 200 if it gets here
    }

    @PutMapping("/api/offerings/{id}")
    public Offering updateOffering(@PathVariable long id, @Valid @RequestBody OfferingRequest updatedOfferingRequest){
        return service.update(id, updatedOfferingRequest);
    }

    @DeleteMapping("/api/offerings/{id}")
    public Offering deactivateOffering(@PathVariable long id) {
        return service.deactivate(id);
    }

}
