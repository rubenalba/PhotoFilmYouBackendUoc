package edu.uoc.epcsd.catalog.domain.service;


import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.repository.CategoryRepository;
import edu.uoc.epcsd.catalog.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Log4j2
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> findAllCategories() {
        return categoryRepository.findAllCategories();
    }

    @Override
    public Optional<Category> findCategoryById(Long id) {
        return categoryRepository.findCategoryById(id);
    }

    @Override
    public List<Category> findCategoriesByExample(Category category) {
        return categoryRepository.findCategoriesByExample(category);
    }

    @Override
    public Long createCategory(Category category) {
        return categoryRepository.createCategory(category);
    }

    @Override
    public void updateCategory(Category category){
        categoryRepository.updateCategory(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        Category category = categoryRepository.findCategoryById(categoryId).orElseThrow(IllegalArgumentException::new);
        categoryRepository.deleteCategory(category);
    }
}
