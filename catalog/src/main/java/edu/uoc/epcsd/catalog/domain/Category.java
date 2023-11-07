package edu.uoc.epcsd.catalog.domain;

import lombok.*;
import lombok.experimental.SuperBuilder;


@Getter
@Setter
@EqualsAndHashCode
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Category extends CatalogElement {

    private Long parentId;

}
