package edu.uoc.epcsd.catalog.integrationTests;

import edu.uoc.epcsd.catalog.domain.Category;
import edu.uoc.epcsd.catalog.domain.repository.CategoryRepository;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.CategoryEntity;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.CategoryRepositoryImpl;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.SpringDataCategoryRepository;
import edu.uoc.epcsd.catalog.infrastructure.repository.jpa.SpringDataProductRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;


@RunWith(SpringRunner.class)
@DataJpaTest
@EntityScan("edu.uoc.epcsd.catalog.infrastructure.repository.jpa")
@AutoConfigureTestDatabase(replace= AutoConfigureTestDatabase.Replace.NONE)
public class CatalogRepositoryIntegrationTest { /*
    @Autowired
    private TestEntityManager entityManager;
    @Autowired
    private SpringDataCategoryRepository springDataCategoryRepository;
    @Autowired
    private SpringDataProductRepository jpaProductRepository;
    private CategoryRepository categoryRepository;
    @Test
    public void whenFindCategoryById_thenReturnCategory() {
    	 categoryRepository = new CategoryRepositoryImpl(springDataCategoryRepository, jpaProductRepository);
         Category categoria1 = new Category();
         categoria1.setName("Cámaras");
         categoria1.setDescription("Cámaras");
         CategoryEntity category = CategoryEntity.fromDomain(categoria1);

        CategoryEntity persisted =entityManager.persist(category);
        entityManager.flush();

        Optional<Category> found = categoryRepository.findCategoryById(persisted.getId());
        System.out.println(found);
        assertThat(found).isNotEmpty();
        assertThat(found.get().getId()).isEqualTo(category.getId());
        assertThat(found.get().getName()).isEqualTo(category.getName());
    }*/
}
