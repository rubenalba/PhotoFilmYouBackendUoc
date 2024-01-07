package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.util.AssertionErrors.assertEquals;

import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.*;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

public class CategoryRepositoryImplUnitTest {

  private final SpringDataCategoryRepository jpaRepository = mock(SpringDataCategoryRepository.class);
  private final SpringDataProductRepository jpaProductRepository = mock(SpringDataProductRepository.class);

  private final CategoryRepositoryImpl categoryRepository = new CategoryRepositoryImpl(jpaRepository, jpaProductRepository);


  @Test
  public void testFindAllCategories() {
    when(jpaRepository.findAll()).thenReturn(List.of(new CategoryEntity(), new CategoryEntity()));

    List<Category> categories = categoryRepository.findAllCategories();

    verify(jpaRepository, times(1)).findAll();

    assertEquals("List has 2 elements",2 , categories.size());
  }

  @Test
  public void testFindCategoryById() {
    Long categoryId = 1L;
    CategoryEntity categoryEntity = new CategoryEntity();
    when(jpaRepository.findById(categoryId)).thenReturn(Optional.of(categoryEntity));

    Optional<Category> categoryOptional = categoryRepository.findCategoryById(categoryId);

    verify(jpaRepository, times(1)).findById(categoryId);
    assertTrue(categoryOptional.isPresent());
  }

  @Test
  public void testUpdateCategory() {
    Category category = new Category();
    category.setId(1L);
    category.setName("Updated Category");

    when(jpaRepository.getById(category.getId())).thenReturn(new CategoryEntity());
    when(jpaRepository.save(any(CategoryEntity.class))).thenReturn(new CategoryEntity());

    categoryRepository.updateCategory(category);

    verify(jpaRepository, times(1)).getById(category.getId());
    verify(jpaRepository, times(1)).save(any(CategoryEntity.class));
  }

  @Test
  public void testDeleteCategory() {
    // Arrange
    Category category = new Category();
    category.setId(4L);
    when(jpaRepository.getById(4L)).thenReturn(new CategoryEntity());

    //Act
    categoryRepository.deleteCategory(category);

    //Assert
    verify(jpaRepository, times(2)).getById(4L);
    verify(jpaRepository, times(1)).deleteById(any());
    verify(jpaProductRepository, times(1)).findProductsByCategoryId(any());
  }
}
