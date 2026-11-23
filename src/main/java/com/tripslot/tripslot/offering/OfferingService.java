package com.tripslot.tripslot.offering;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OfferingService {

    private final Map<Long, Offering> offerings = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    //return list of all offerings
    public List<Offering> findAll() {
        return List.copyOf(offerings.values());
    }

    //create a new offering given the values, put it inside the hashmap and return it
    public Offering create(OfferingRequest input){
        long id = nextId.getAndIncrement();
        Offering newOffering = new Offering(id, input.title(), input.description(),
                input.category(), input.location(), input.latitude(),
                input.longitude(), input.priceCents(), input.durationMinutes(), true);
        offerings.put(id, newOffering);
        return newOffering;
    }

    //find offering by id
    public Optional<Offering> findById(long id){
        return Optional.ofNullable(offerings.get(id));
    }

    //update an offering
    public Optional<Offering> update(long id, OfferingRequest newInput){
        Optional<Offering> offering = findById(id);
        if(offering.isEmpty()){
            return Optional.empty();
        }
        Offering updatedOffering = new Offering(id, newInput.title(), newInput.description(),
                newInput.category(), newInput.location(), newInput.latitude(),
                newInput.longitude(), newInput.priceCents(), newInput.durationMinutes(), offering.get().active());

        offerings.replace(id, updatedOffering);
        return Optional.of(updatedOffering);
    }

    //deactivate an offering
    public Optional<Offering> deactivate(long id){
        Optional<Offering> offering = findById(id);
        if(offering.isEmpty()){
            return Optional.empty();
        }
        Offering deactivatedOffering = new Offering(id, offering.get().title(), offering.get().description(),
                offering.get().category(), offering.get().location(), offering.get().latitude(),
                offering.get().longitude(), offering.get().priceCents(), offering.get().durationMinutes(), false);

        offerings.replace(id, deactivatedOffering);
        return Optional.of(deactivatedOffering);
    }


}

