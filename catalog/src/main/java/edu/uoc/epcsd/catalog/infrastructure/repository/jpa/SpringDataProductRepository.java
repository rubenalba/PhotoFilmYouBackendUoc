package edu.uoc.epcsd.catalog.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataProductRepository extends JpaRepository<ProductEntity, Long> {

//    public List<ProductEntity> findCategoryEntityByNameContaining(String name);

//    public List<ProductEntity> findCategoryEntityByDescriptionContaining(String description);

    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId")
    List<ProductEntity> findProductsByCategoryId(@Param("categoryId") Long categoryId);

}
