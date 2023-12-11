package edu.uoc.epcsd.notification.infrastructure.kafka;

import lombok.*;

@ToString
@Getter
@Setter
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductMessage {

    private Long productId;

}
