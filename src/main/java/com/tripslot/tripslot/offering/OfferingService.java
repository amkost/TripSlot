package com.tripslot.tripslot.offering;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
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
    public Offering findById(long id) {
        Offering offering = offerings.get(id);
        if (offering == null) {
            throw new OfferingNotFoundException(id);
        }
        return offering;
    }

    //update an offering
    public Offering update(long id, OfferingRequest newInput){
        Offering offering = findById(id);
        //no isEmpty check needed
        Offering updatedOffering = new Offering(id, newInput.title(), newInput.description(),
                newInput.category(), newInput.location(), newInput.latitude(),
                newInput.longitude(), newInput.priceCents(), newInput.durationMinutes(), offering.active());

        offerings.replace(id, updatedOffering);
        return updatedOffering;
    }

    //deactivate an offering
    public Offering deactivate(long id){
        Offering offering = findById(id);
        //no isEmpty check needed
        Offering deactivatedOffering = new Offering(id, offering.title(), offering.description(),
                offering.category(), offering.location(), offering.latitude(),
                offering.longitude(), offering.priceCents(), offering.durationMinutes(), false);

        offerings.replace(id, deactivatedOffering);
        return deactivatedOffering;
    }


}

