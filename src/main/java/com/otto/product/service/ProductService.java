
package com.otto.product.service;

import com.otto.product.dto.ProductRequest;
import com.otto.product.dto.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    List<ProductResponse> getAll();

    ProductResponse getById(UUID id);

    ProductResponse update(UUID id, ProductRequest request);

    void delete(UUID id);
}
