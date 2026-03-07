
package com.otto.product.service.impl;

import com.otto.product.dto.ProductRequest;
import com.otto.product.dto.ProductResponse;
import com.otto.product.entity.Product;
import com.otto.product.exception.ProductNotFoundException;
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
        p.setAvailable(
                request.available() != null ? request.available() : true
        );

        Product saved = repository.save(p);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
//    Did not put @cacheable here as everytime we do a create operation, We need to make all entries as false
//     In create method @CacheEvict(value = "products", allEntries = true)
    public List<ProductResponse> getAll() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    @Transactional(readOnly = true)
    public ProductResponse getById(UUID id) {

        Product p = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return mapToResponse(p);
    }

    @Override
    @CachePut(value = "products", key = "#id")
    public ProductResponse update(UUID id, ProductRequest request) {

        Product p = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        p.setName(request.name());
        p.setDescription(request.description());
        p.setPrice(request.price());
        p.setAvailable(
                request.available() != null ? request.available() : true
        );

        return mapToResponse(p);
    }

    @Override
    @CacheEvict(value = "products", key = "#id")
    public void delete(UUID id) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        repository.delete(p);
    }


    private ProductResponse mapToResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getAvailable()
        );
    }
}
