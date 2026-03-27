package com.yuva.service;

import com.yuva.model.Product;
import com.yuva.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // GET BY ID
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // SAVE
    public void addProduct(Product product) {

        if(product.getName() == null){
            throw new RuntimeException("Name required");
        }

        repository.save(product); // SAVED IN DB
    }

    // UPDATE
    public void updateProduct(Long id, Product product) {

        Product existing = getProductById(id);

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());

        repository.save(existing);
    }

    // DELETE
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}