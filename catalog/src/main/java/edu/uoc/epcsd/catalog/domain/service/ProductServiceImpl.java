package edu.uoc.epcsd.catalog.domain.service;

import edu.uoc.epcsd.catalog.domain.Product;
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
public class ProductServiceImpl implements ProductService {

    private final ItemService itemService;

    private final ProductRepository productRepository;

    public List<Product> findAllProducts() {
        return productRepository.findAllProducts();
    }

    public Optional<Product> findProductById(Long id) {
        return productRepository.findProductById(id);
    }

    public List<Product> findProductsByExample(Product product) {
        return productRepository.findProductsByExample(product);
    }

    public Long createProduct(Product product) {
        return productRepository.createProduct(product);
    }

    public void deleteProduct(Long id) {

        Product product = productRepository.findProductById(id).orElseThrow(IllegalArgumentException::new);

        itemService.findByProductId(id).stream().forEach(item -> itemService.deleteItem(item.getSerialNumber()));

        productRepository.deleteProduct(product);
    }

    @Override
    public void updateProduct(Product product) {
        Optional<Product> existingProduct = productRepository.findProductById(product.getId());

        if (existingProduct.isPresent()) {
            Product currentProduct = existingProduct.get();

            currentProduct.setName(product.getName());
            currentProduct.setDescription(product.getDescription());
            currentProduct.setDailyPrice(product.getDailyPrice());
            currentProduct.setModel(product.getModel());
            currentProduct.setBrand(product.getBrand());
            currentProduct.setCategoryId(product.getCategoryId());


            productRepository.updateProduct(currentProduct);
        } else {
            throw new IllegalArgumentException("Product not found");
        }
    }
}
