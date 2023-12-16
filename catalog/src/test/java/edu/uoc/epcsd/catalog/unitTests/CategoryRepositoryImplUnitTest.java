package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.util.AssertionErrors.assertEquals;

import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.CategoryEntity;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.CategoryRepositoryImpl;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.SpringDataCategoryRepository;
import java.util.List;
import java.util.Optional;
import org.apache.zookeeper.Op;
import org.junit.jupiter.api.Test;

public class CategoryRepositoryImplUnitTest {

  private final SpringDataCategoryRepository jpaRepository = mock(SpringDataCategoryRepository.class);

  private CategoryRepositoryImpl categoryRepository = new CategoryRepositoryImpl(jpaRepository);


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
}
