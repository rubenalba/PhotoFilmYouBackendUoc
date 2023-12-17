package edu.uoc.epcsd.catalog.unitTests;

import edu.uoc.epcsd.catalog.application.rest.response.GetProductResponse;
import edu.uoc.epcsd.catalog.domain.Product;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class GetProductResponseUnitTest {

  @Test
  void fromDomain() {
    Product expected = new Product(10.0,"new brand","666",1L);
    expected.setId(1L);
    expected.setName("Test name");
    expected.setDescription("Test description");

    GetProductResponse actual = GetProductResponse.fromDomain(expected);

    assertEquals(expected.getId(),actual.getId());
    assertEquals(expected.getName(),actual.getName());
    assertEquals(expected.getDescription(),actual.getDescription());
    assertEquals(expected.getBrand(),actual.getBrand());
    assertEquals(expected.getDailyPrice(),actual.getDailyPrice());
    assertEquals(expected.getModel(),actual.getModel());
    assertEquals(expected.getCategoryId(),actual.getCategoryId());
  }
}
