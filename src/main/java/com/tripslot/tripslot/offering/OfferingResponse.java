package com.tripslot.tripslot.offering;

public record OfferingResponse(
        Long id,
        String title,
        String description,
        Category category,
        String location,
        double latitude,
        double longitude,
        int priceCents,
        int durationMinutes,
        boolean active
) {}
