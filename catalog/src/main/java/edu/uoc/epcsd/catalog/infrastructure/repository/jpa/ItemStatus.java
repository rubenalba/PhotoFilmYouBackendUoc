package edu.uoc.epcsd.catalog.infrastructure.repository.jpa;

public enum ItemStatus {

    OPERATIONAL,
    NON_OPERATIONAL;

    // translate by ordinal position
    static ItemStatus fromDomain(edu.uoc.epcsd.catalog.domain.ItemStatus status) {
        return ItemStatus.values()[status.ordinal()];
    }

    // translate by ordinal position
    static edu.uoc.epcsd.catalog.domain.ItemStatus toDomain(ItemStatus status) {
        return edu.uoc.epcsd.catalog.domain.ItemStatus.values()[status.ordinal()];
    }
}
