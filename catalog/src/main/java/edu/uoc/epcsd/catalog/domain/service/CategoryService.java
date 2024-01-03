package edu.uoc.epcsd.catalog.domain.service;

import edu.uoc.epcsd.catalog.domain.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    List<Category> findAllCategories();

    Optional<Category> findCategoryById(Long id);

    List<Category> findCategoriesByExample(Category category);

    Long createCategory(Category category);

    void updateCategory(Category category);

    void deleteCategory(Long categoryId);
}
