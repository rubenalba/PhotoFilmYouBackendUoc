package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.uoc.epcsd.catalog.domain.service.ProductService;
import edu.uoc.epcsd.catalog.domain.service.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import edu.uoc.epcsd.catalog.domain.Product;
import edu.uoc.epcsd.catalog.domain.repository.ProductRepository;

public class ProductCatalogServiceUnitTest {

	@Mock
	private ProductRepository productCatalogRepository;

	@InjectMocks
	private ProductServiceImpl productCatalogService;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testGetAllProducts() {
		// Simular los datos de prueba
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

		// Simular el comportamiento del repositorio
		when(productCatalogRepository.findAllProducts()).thenReturn(productList);

		// Llamar al método que se va a probar
		List<Product> result = productCatalogService.findAllProducts();

		// Verificar el resultado
		assertEquals(2, result.size());
		assertEquals("Product 1", result.get(0).getName());
		assertEquals("Description 2", result.get(1).getDescription());
	}

	@Test
	public void testGetProductById() {
		// Simular el ID del producto
		long productId = 1L;

		// Simular el producto de prueba
		Product product = new Product();
		product.setId(productId);
		product.setName("Product 1");
		product.setDescription("Description 1");

		// Simular el comportamiento del repositorio
		when(productCatalogRepository.findProductById(productId)).thenReturn(Optional.of(product));

		// Llamar al método que se va a probar
		Optional<Product> result = productCatalogService.findProductById(productId);

		// Verificar el resultado
		assertEquals("Product 1", result.get().getName());
		assertEquals("Description 1", result.get().getDescription());
	}

	@Test
	public void testGetProductByIdNonexistent() {
		// Simular el ID del producto inexistente
		long productId = 3L;

		// Simular el comportamiento del repositorio
		when(productCatalogRepository.findProductById(productId)).thenReturn(Optional.empty());

		// Verificar que se lanza una excepción al buscar un producto inexistente
		/*assertThrows(IllegalArgumentException.class, () -> {
			productCatalogService.findProductById(productId);
		});*/

		assertEquals(Optional.empty(), productCatalogService.findProductById(productId));
	}
}
