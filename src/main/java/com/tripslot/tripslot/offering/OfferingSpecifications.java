package com.tripslot.tripslot.offering;

import org.springframework.data.jpa.domain.Specification;

public class OfferingSpecifications {
    public static Specification<Offering> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("active"));
    }

    public static Specification<Offering> hasLocation(String location){
        return (root, query, cb) -> cb.equal(root.get("location"), location);
    }

    public static Specification<Offering> hasCategory(Category category){
        return (root, query, cb) -> cb.equal(root.get("category"), category);
    }

    public static Specification<Offering> priceAtLeast(int minPrice) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("priceCents"), minPrice);
    }

    public static Specification<Offering> priceAtMost(int maxPrice) {
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("priceCents"), maxPrice);
    }
}
