package edu.uoc.epcsd.catalog.unitTests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.uoc.epcsd.catalog.application.rest.CategoryRESTController;
import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.service.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class CategoryControllerUnitTest {

	private MockMvc mockMvc;
	private CategoryService categoryService;
	private CategoryRESTController categoryRESTController;
	private List<Category> categories;

	@BeforeEach
	public void setUp() {
		categoryService = mock(CategoryService.class);
		categoryRESTController = new CategoryRESTController(categoryService);
		mockMvc = MockMvcBuilders.standaloneSetup(categoryRESTController).build();

		Category category1 = Category.builder()
				.name("Cámaras")
				.description("Cámaras")
				.build();
		Category category2 = Category.builder()
				.name("Cámaras de Fotos")
				.description("Cámaras de Fotos")
				.build();
		categories = Arrays.asList(category1, category2);
	}

	@Test
	public void testFindAllCategories() throws Exception {
		// Simular el comportamiento del CategoryService
		when(categoryService.findAllCategories()).thenReturn(categories);

		// Realizar la solicitud GET a /categories y verificar la respuesta
		MvcResult result = mockMvc.perform(get("/categories"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$", hasSize(2)))
				.andReturn();

		// Convertir la respuesta JSON a una lista de objetos Category
		ObjectMapper mapper = new ObjectMapper();
		List<Category> actual = mapper.readValue(result.getResponse().getContentAsString(),
				new TypeReference<List<Category>>() {});

		// Verificar que la lista devuelta por el controlador es igual a la lista simulada
		assertTrue(actual.containsAll(categories));
		assertTrue(categories.containsAll(actual));
	}
}
