package edu.uoc.epcsd.catalog.infrastructure.repository.jpa;

public interface DomainTranslatable<T> {

    T toDomain();

}
