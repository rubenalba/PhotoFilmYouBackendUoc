package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.uoc.epcsd.catalog.application.rest.ProductRESTController;
import edu.uoc.epcsd.catalog.domain.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import edu.uoc.epcsd.catalog.domain.Product;
import org.springframework.http.ResponseEntity;


public class ProductCatalogServiceUnitTest {

	private ProductService productService;
	private ProductRESTController productRESTController;

	@BeforeEach
	public void setUp() {
		productService = mock(ProductService.class);
		productRESTController = new ProductRESTController(productService);
	}

	@Test
	public void testFindAllProducts() {
		// Arrange
		List<Product> productList = new ArrayList<>();
		Product producto = new Product();
		producto.setId(1L);
		producto.setName("Product 1");
		producto.setDescription("Description 1");
		productList.add(producto);

		Product producto2 = new Product();
		producto2.setId(2L);
		producto2.setName("Product 2");
		producto2.setDescription("Description 2");
		productList.add(producto2);

		when(productService.findAllProducts()).thenReturn(productList);

		// Act
		List<Product> result = productService.findAllProducts();

		// Assert
		assertEquals(2, result.size());
		assertEquals("Product 1", result.get(0).getName());
		assertEquals("Description 2", result.get(1).getDescription());
	}

	@Test
	public void testFindProductById() {
		//Arrange
		long productId = 1L;
		Product product = new Product();
		product.setId(productId);
		product.setName("Product 1");
		product.setDescription("Description 1");

		when(productService.findProductById(productId)).thenReturn(Optional.of(product));

		// Act
		Optional<Product> result = productService.findProductById(productId);

		// Assert
		assertEquals("Product 1", result.get().getName());
		assertEquals("Description 1", result.get().getDescription());
	}

	@Test
	public void testFindProductByIdNonexistent() {
		// Arrange
		long productId = 3L;

		when(productService.findProductById(productId)).thenReturn(Optional.empty());

		//Assert
		assertEquals(Optional.empty(), productService.findProductById(productId));
	}

	@Test
	public void updateProduct_updatesFields_OnCall(){
		// Arrange
		Long productId = 1L;
		Product productToUpdate = new Product();
		productToUpdate.setId(productId);
		productToUpdate.setName("NewName");
		productToUpdate.setDescription("NewDescription");
		productToUpdate.setBrand("NewBrand");
		productToUpdate.setModel("NewModel");
		productToUpdate.setDailyPrice(19.99);

		Product existingProduct = new Product();
		existingProduct.setId(productId);
		existingProduct.setName("OldName");
		existingProduct.setDescription("OldDescription");
		existingProduct.setBrand("OldBrand");
		existingProduct.setModel("OldModel");
		existingProduct.setDailyPrice(15.99);

		when(productService.findProductById(productId)).thenReturn(Optional.of(existingProduct));

		// Act
		ResponseEntity<Void> responseEntity = productRESTController.updateProduct(productId, productToUpdate);

		// Assert
		assertEquals(ResponseEntity.noContent().build(), responseEntity);
		assertEquals("NewName", existingProduct.getName());
		assertEquals("NewDescription", existingProduct.getDescription());
		assertEquals("NewBrand", existingProduct.getBrand());
		assertEquals("NewModel", existingProduct.getModel());
		assertEquals(19.99, existingProduct.getDailyPrice());

		// Verify
		verify(productService, times(1)).updateProduct(existingProduct);
	}

	@Test
	void updateProduct_ReturnsNotFound_WhenProductDoesNotExist() {
		// Arrange
		Long productId = 1L;
		Product productToUpdate = new Product();
		when(productService.findProductById(productId)).thenReturn(Optional.empty());

		// Act
		ResponseEntity<Void> responseEntity = productRESTController.updateProduct(productId, productToUpdate);

		// Assert
		assertEquals(ResponseEntity.notFound().build(), responseEntity);

		// Verify
		verify(productService, never()).updateProduct(any());
	}
}
