package edu.uoc.epcsd.catalog.infrastructure.repository.jpa;


import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.data.domain.ExampleMatcher.GenericPropertyMatchers.contains;

@Component
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class CategoryRepositoryImpl implements CategoryRepository {

    private final SpringDataCategoryRepository jpaRepository;
    private final SpringDataProductRepository jpaProductRepository;

    @Override
    public List<Category> findAllCategories() {
        return jpaRepository.findAll().stream().map(CategoryEntity::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Category> findCategoryById(Long id) {
        return jpaRepository.findById(id).map(CategoryEntity::toDomain);
    }

    public List<Category> findCategoriesByExample(Category category) {

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withMatcher("name", contains().ignoreCase())
                .withMatcher("description", contains().ignoreCase());


        CategoryEntity categoryEntity = CategoryEntity.fromDomain(category);
        if (category.getParentId() != null) {
            categoryEntity.setParent(jpaRepository.findById((category.getParentId())).orElseThrow(IllegalArgumentException::new));
        }

        Example<CategoryEntity> example = Example.of(categoryEntity, matcher);

        return jpaRepository.findAll(example).stream().map(CategoryEntity::toDomain).collect(Collectors.toList());
    }

    @Override
    public Long createCategory(Category category) {

        CategoryEntity parentCategory = null;
        if (category.getParentId() != null) {
            parentCategory = jpaRepository.findById(category.getParentId()).orElseThrow(IllegalArgumentException::new);
        }

        CategoryEntity categoryEntity = CategoryEntity.fromDomain(category);
        categoryEntity.setParent(parentCategory);

        return jpaRepository.save(categoryEntity).getId();
    }

    @Override
    public void updateCategory(Category category) {
        CategoryEntity categoryEntity = CategoryEntity.fromDomain(category);
        categoryEntity.setId(jpaRepository.getById(category.getId()).getId());
        categoryEntity.setParent(jpaRepository.getById(category.getParentId()));
        jpaRepository.save(categoryEntity);
    }

    @Override
    public void deleteCategory(Category category) {
        UnlinkProductInCategory(category);
        deleteCategoryChildren(category);

        jpaRepository.deleteById(jpaRepository.getById(category.getId()).getId());
    }

    private void deleteCategoryChildren(Category category) {
        CategoryEntity categoryEntity = CategoryEntity.fromDomain(category);
        categoryEntity.setChildren(jpaRepository.getById(category.getId()).getChildren());
        if(categoryEntity.getChildren() != null ){
            for (CategoryEntity child: categoryEntity.getChildren()) {
                deleteCategory(child.toDomain());
            }
        }
    }

    private void UnlinkProductInCategory(Category category) {
        List<ProductEntity> products = jpaProductRepository.findProductsByCategoryId(category.getId());
        for(ProductEntity p : products){
            p.setCategory(null);
            jpaProductRepository.save(p);
        }
    }
}
