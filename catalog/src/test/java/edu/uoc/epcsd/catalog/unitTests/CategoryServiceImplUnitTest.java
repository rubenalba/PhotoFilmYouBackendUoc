package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.repository.CategoryRepository;
import edu.uoc.epcsd.catalog.domain.service.CategoryServiceImpl;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

public class CategoryServiceImplUnitTest {

  private final CategoryRepository categoryRepository = mock(CategoryRepository.class);

  private final CategoryServiceImpl categoryService = new CategoryServiceImpl(categoryRepository);

  @Test
  void findAllCategories_ShouldReturnListOfCategories() {
    Category category1 = new Category(1L);
    Category category2 = new Category(2L);
    List<Category> expectedCategories = List.of(category1, category2);

    when(categoryRepository.findAllCategories()).thenReturn(expectedCategories);

    List<Category> actualCategories = categoryService.findAllCategories();

    assertEquals(expectedCategories, actualCategories);
  }

  @Test
  void findCategoryById_ShouldReturnCategoryIfExists() {
    Long categoryId = 1L;
    Category expectedCategory = new Category(1L);

    when(categoryRepository.findCategoryById(categoryId)).thenReturn(Optional.of(expectedCategory));

    Optional<Category> actualCategory = categoryService.findCategoryById(categoryId);

    assertTrue(actualCategory.isPresent());
    assertEquals(expectedCategory, actualCategory.get());
  }

  @Test
  void findCategoryById_ShouldReturnEmptyOptionalIfCategoryDoesNotExist() {
    Long categoryId = 1L;

    when(categoryRepository.findCategoryById(categoryId)).thenReturn(Optional.empty());

    Optional<Category> actualCategory = categoryService.findCategoryById(categoryId);

    assertTrue(actualCategory.isEmpty());
  }
}
