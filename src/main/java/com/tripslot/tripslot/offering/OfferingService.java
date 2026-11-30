package com.tripslot.tripslot.offering;

import com.tripslot.tripslot.common.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OfferingService {

    private final OfferingRepository repository;

    public OfferingService(OfferingRepository repository) {
        this.repository = repository;
    }


    public PageResponse<OfferingResponse> search(String location, Category category, Integer minPrice, Integer maxPrice, Pageable pageRequest){
        Specification<Offering> spec = OfferingSpecifications.isActive();
        if (location != null) {
            spec = spec.and(OfferingSpecifications.hasLocation(location));
        }
        if (category != null){
            spec = spec.and(OfferingSpecifications.hasCategory(category));
        }
        if (minPrice != null){
            spec = spec.and(OfferingSpecifications.priceAtLeast(minPrice));
        }
        if (maxPrice != null){
            spec = spec.and(OfferingSpecifications.priceAtMost(maxPrice));
        }

        //repository returns a page
        Page<Offering> page = repository.findAll(spec, pageRequest);

        //we turn the contents of page into a List of OfferingResponse
        List<OfferingResponse> responseList = new ArrayList<>();
        for(Offering offering : page.getContent()){
            responseList.add(toResponse(offering));
        }

        //we build the PageResponse using the List
        return new PageResponse<>(
                responseList,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );

    }

    public OfferingResponse create(OfferingRequest input){
        Offering offering = new Offering();

        offering.setTitle(input.title());
        offering.setDescription(input.description());
        offering.setCategory(input.category());
        offering.setLocation(input.location());
        offering.setLatitude(input.latitude());
        offering.setLongitude(input.longitude());
        offering.setPriceCents(input.priceCents());
        offering.setDurationMinutes(input.durationMinutes());
        offering.setActive(true);

        Offering saved = repository.save(offering);
        return toResponse(saved);
    }

    //find offering by id, throw OfferingNotFoundException
    public OfferingResponse findById(long id) {
        Optional<Offering> offering = repository.findById(id);
        if (offering.isEmpty()){
            throw new OfferingNotFoundException(id);
        }
        return toResponse(offering.get());
    }

    //update an offering
    public OfferingResponse update(long id, OfferingRequest input){
        Optional<Offering> oldOffering = repository.findById(id); //use the repository.findById(id) instead of the version of findById we created  because we want to get back Offering, not OfferingResponse
        if (oldOffering.isEmpty()){
            throw new OfferingNotFoundException(id);
        }
        Offering offering = oldOffering.get();

        offering.setTitle(input.title());
        offering.setDescription(input.description());
        offering.setCategory(input.category());
        offering.setLocation(input.location());
        offering.setLatitude(input.latitude());
        offering.setLongitude(input.longitude());
        offering.setPriceCents(input.priceCents());
        offering.setDurationMinutes(input.durationMinutes());

        Offering saved = repository.save(offering); //because we loaded the old offering it has kept the id and will update the old instance on the table instead of creating a new one
        return toResponse(saved);
    }

    //deactivate an offering
    public OfferingResponse deactivate(long id){
        Optional<Offering> oldOffering = repository.findById(id); //use the repository.findById(id) instead of the version of findById we created  because we want to get back Offering, not OfferingResponse
        if (oldOffering.isEmpty()){
            throw new OfferingNotFoundException(id);
        }
        Offering offering = oldOffering.get();

        offering.setActive(false);

        Offering saved = repository.save(offering);
        return toResponse(saved);
    }

    private OfferingResponse toResponse(Offering offering) {
        return new OfferingResponse(
                offering.getId(),
                offering.getTitle(),
                offering.getDescription(),
                offering.getCategory(),
                offering.getLocation(),
                offering.getLatitude(),
                offering.getLongitude(),
                offering.getPriceCents(),
                offering.getDurationMinutes(),
                offering.isActive()
        );
    }


}