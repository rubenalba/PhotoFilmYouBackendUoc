package edu.uoc.epcsd.catalog.infrastructure.repository.jpa;

import edu.uoc.epcsd.catalog.domain.Product;
import edu.uoc.epcsd.catalog.domain.repository.ProductRepository;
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
public class ProductRepositoryImpl implements ProductRepository {

    private final SpringDataProductRepository jpaRepository;

    private final SpringDataCategoryRepository jpaCategoryRepository;

    @Override
    public List<Product> findAllProducts() {
        return jpaRepository.findAll().stream().map(ProductEntity::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        return jpaRepository.findById(id).map(ProductEntity::toDomain);
    }

    @Override
    public List<Product> findProductsByExample(Product product) {

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withMatcher("name", contains().ignoreCase());


        ProductEntity productEntity = ProductEntity.fromDomain(product);
        if (product.getCategoryId() != null) {
            productEntity.setCategory(jpaCategoryRepository.findById((product.getCategoryId())).orElseThrow(IllegalArgumentException::new));
        }

        Example<ProductEntity> example = Example.of(productEntity, matcher);

        return jpaRepository.findAll(example).stream().map(ProductEntity::toDomain).collect(Collectors.toList());
    }

    @Override
    public Long createProduct(Product product) {
        ProductEntity productEntity = ProductEntity.fromDomain(product);
        productEntity.setCategory(jpaCategoryRepository.getById(product.getCategoryId()));

        return jpaRepository.save(productEntity).getId();
    }

    @Override
    public void deleteProduct(Product product) {
        jpaRepository.delete(ProductEntity.fromDomain(product));
    }

    @Override
    public void updateProduct(Product product) {
        Optional<ProductEntity> optionalProductEntity = jpaRepository.findById(product.getId());

        if (optionalProductEntity.isPresent()) {
            ProductEntity existingProductEntity = optionalProductEntity.get();


            existingProductEntity.setName(product.getName());
            existingProductEntity.setDescription(product.getDescription());
            existingProductEntity.setDailyPrice(product.getDailyPrice());
            existingProductEntity.setModel(product.getModel());
            existingProductEntity.setBrand(product.getBrand());


            if (product.getCategoryId() != null) {
                existingProductEntity.setCategory(jpaCategoryRepository.findById(product.getCategoryId())
                        .orElseThrow(() -> new IllegalArgumentException("Category not found")));
            }

            jpaRepository.save(existingProductEntity);
        } else {
            throw new IllegalArgumentException("Product not found");
        }
    }


}
