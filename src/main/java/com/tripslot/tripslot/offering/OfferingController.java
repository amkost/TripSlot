package com.tripslot.tripslot.offering;

import jakarta.validation.Valid;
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
    public Offering createOffering(@Valid @RequestBody OfferingRequest input) {
        return service.create(input);
    }

    @GetMapping("/api/offerings/{id}")
    public ResponseEntity<Offering> getOffering(@PathVariable long id) {
        Optional<Offering> found = service.findById(id);
        if(found.isEmpty()){
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(found.get());
        }

    }

    @PutMapping("/api/offerings/{id}")
    public ResponseEntity<Offering> updateOffering(@PathVariable long id, @Valid @RequestBody OfferingRequest updatedOfferingRequest){
        Optional<Offering> updatedOffering = service.update(id, updatedOfferingRequest);
        if(updatedOffering.isEmpty()){
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(updatedOffering.get());
        }

    }

    @DeleteMapping("/api/offerings/{id}")
    public ResponseEntity<Offering> deactivateOffering(@PathVariable long id){
        Optional<Offering> deactivatedOffering = service.deactivate(id);
        if(deactivatedOffering.isEmpty()){
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(deactivatedOffering.get());
        }
    }

}
