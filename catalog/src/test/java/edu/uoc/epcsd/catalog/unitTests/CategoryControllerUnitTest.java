package edu.uoc.epcsd.catalog.unitTests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.uoc.epcsd.catalog.application.rest.CategoryRESTController;
import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.service.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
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
		// Simulate repository
		when(categoryService.findAllCategories()).thenReturn(categories);

		// Make GET request to /categories and verify response
		MvcResult result = mockMvc.perform(get("/categories"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$", hasSize(2)))
				.andReturn();

		// Transform JSON response to a list of Category objects
		ObjectMapper mapper = new ObjectMapper();
		List<Category> actual = mapper.readValue(result.getResponse().getContentAsString(),
				new TypeReference<List<Category>>() {});

		// Verify the result with simulated categories
		assertTrue(actual.containsAll(categories));
		assertTrue(categories.containsAll(actual));
	}

	@Test
	public void updateCategory_updatesProperly_OnCall(){
		// Arrange
		Long categoryId = 1L;
		Category categoryToUpdate = new Category();
		categoryToUpdate.setName("test");
		categoryToUpdate.setDescription("test");

		Category existingCategory = new Category();
		existingCategory.setId(categoryId);
		existingCategory.setName("name");
		existingCategory.setDescription("description");

		when(categoryService.findCategoryById(categoryId)).thenReturn(Optional.of(existingCategory));

		// Act
		ResponseEntity<Void> responseEntity = categoryRESTController.updateCategory(categoryId, categoryToUpdate);

		// Assert
		assertEquals(ResponseEntity.noContent().build(), responseEntity);
		assertEquals("test", existingCategory.getName());
		assertEquals("test", existingCategory.getDescription());

		// Verify
		verify(categoryService, times(1)).updateCategory(existingCategory);
	}

	@Test
	public void updateCategory_ReturnsNoContent_OnCall(){
		// Arrange
		Long categoryId = 1L;
		Category categoryToUpdate = new Category();
		categoryToUpdate.setName("test");
		categoryToUpdate.setDescription("test");

		Category category = new Category();
		category.setId(categoryId);

		when(categoryService.findCategoryById(categoryId)).thenReturn(Optional.of(category));

		// Act
		ResponseEntity<Void> responseEntity = categoryRESTController.updateCategory(categoryId, categoryToUpdate);

		// Assert
		assertEquals(ResponseEntity.noContent().build(), responseEntity);
		assertEquals(categoryToUpdate.getName(), category.getName());
		assertEquals(categoryToUpdate.getDescription(), category.getDescription());

		// Verify
		verify(categoryService, times(1)).updateCategory(category);
	}

	@Test
	public void updateCategory_ReturnsNotFound_WhenCategoryDoesNotExist() {
		// Arrange
		Long categoryId = 99L;
		Category categoryToUpdate = new Category();
		when(categoryService.findCategoryById(categoryId)).thenReturn(Optional.empty());

		// Act
		ResponseEntity<Void> responseEntity = categoryRESTController.updateCategory(categoryId, categoryToUpdate);

		// Assert
		assertEquals(ResponseEntity.notFound().build(), responseEntity);

		// Verify
		verify(categoryService, never()).updateCategory(categoryToUpdate);
	}
}
