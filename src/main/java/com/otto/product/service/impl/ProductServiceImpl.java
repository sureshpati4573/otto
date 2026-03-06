
package com.otto.product.service.impl;

import com.otto.product.dto.ProductRequest;
import com.otto.product.dto.ProductResponse;
import com.otto.product.entity.Product;
import com.otto.product.repository.ProductRepository;
import com.otto.product.service.ProductService;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {

        Product p = new Product();
        p.setName(request.name());
        p.setDescription(request.description());
        p.setPrice(request.price());

        Product saved = repository.save(p);

        return new ProductResponse(saved.getId(), saved.getName(), saved.getDescription(), saved.getPrice());
    }

    @Override
    public List<ProductResponse> getAll() {
        return repository.findAll().stream()
                .map(p -> new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getPrice()))
                .toList();
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    public ProductResponse getById(UUID id) {

        Product p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getPrice());
    }

    @Override
    @CachePut(value = "products", key = "#id")
    public ProductResponse update(UUID id, ProductRequest request) {

        Product p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        p.setName(request.name());
        p.setDescription(request.description());
        p.setPrice(request.price());

        Product saved = repository.save(p);

        return new ProductResponse(saved.getId(), saved.getName(), saved.getDescription(), saved.getPrice());
    }

    @Override
    @CacheEvict(value = "products", key = "#id")
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
