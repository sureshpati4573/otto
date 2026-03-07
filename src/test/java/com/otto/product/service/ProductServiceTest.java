package com.otto.product.service;

import com.otto.product.entity.Product;
import com.otto.product.exception.ProductNotFoundException;
import com.otto.product.repository.ProductRepository;
import com.otto.product.service.impl.ProductServiceImpl;
import com.otto.product.dto.ProductRequest;
import com.otto.product.dto.ProductResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createProduct_ShouldReturnResponse() {
        // Arrange
        ProductRequest req = new ProductRequest("Test", "Desc", new BigDecimal("100"), true);

        Product saved = new Product();
        saved.setId(UUID.randomUUID());
        saved.setName(req.name());
        saved.setDescription(req.description());
        saved.setPrice(req.price());
        saved.setAvailable(req.available()?req.available():true);

        when(repository.save(any(Product.class))).thenReturn(saved);

        // Act
        ProductResponse resp = service.create(req);

        // Assert
        assertNotNull(resp);
        assertEquals("Test", resp.name());
        verify(repository, times(1)).save(any(Product.class));
    }

    @Test
    void getById_WhenExists_ShouldReturnProduct() {
        UUID id = UUID.randomUUID();
        Product p = new Product();
        p.setId(id);
        p.setName("X");

        when(repository.findById(id)).thenReturn(Optional.of(p));

        ProductResponse resp = service.getById(id);

        assertEquals("X", resp.name());
        verify(repository).findById(id);
    }

    @Test
    void getById_WhenNotExists_ShouldThrowException() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.getById(id));
    }

    @Test
    void getAll_ShouldReturnList() {
        Product p1 = new Product();
        p1.setId(UUID.randomUUID());

        Product p2 = new Product();
        p2.setId(UUID.randomUUID());

        when(repository.findAll()).thenReturn(List.of(p1, p2));

        List<ProductResponse> list = service.getAll();

        assertEquals(2, list.size());
        verify(repository).findAll();
    }

    @Test
    void delete_ById_ShouldInvokeRepositoryDelete() {
        UUID id = UUID.randomUUID();

        Product product = new Product();
        product.setId(id);

        when(repository.findById(id)).thenReturn(Optional.of(product));

        service.delete(id);

        verify(repository).delete(product);
    }
}