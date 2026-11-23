package com.tripslot.tripslot.offering;

public record OfferingRequest(
        String title,
        String description,
        Category category,
        String location,
        double latitude,
        double longitude,
        int priceCents,
        int durationMinutes
) {}
