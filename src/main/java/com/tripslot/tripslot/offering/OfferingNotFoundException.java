package com.tripslot.tripslot.offering;

public class OfferingNotFoundException extends RuntimeException {
    public OfferingNotFoundException(long id) {
        super("Offering " + id + " not found");
    }
}