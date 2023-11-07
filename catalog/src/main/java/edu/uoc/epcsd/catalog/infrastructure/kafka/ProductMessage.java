package edu.uoc.epcsd.catalog.infrastructure.kafka;

import lombok.*;

@ToString
@Getter
@Setter
@EqualsAndHashCode
@Builder
@AllArgsConstructor
public final class ProductMessage {

    private final Long productId;

}
