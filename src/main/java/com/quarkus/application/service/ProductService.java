package com.quarkus.application.service;

import com.quarkus.application.dto.CreateProductRequest;
import com.quarkus.application.dto.PagedResponse;
import com.quarkus.application.dto.ProductResponse;
import com.quarkus.application.dto.UpdateProductRequest;
import com.quarkus.application.factory.PagedResponseFactory;
import com.quarkus.application.mapper.ProductMapper;
import com.quarkus.domain.Product;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.UUID;

@ApplicationScoped
public class ProductService {
    public final PagedResponseFactory pagedResponseFactory;
    public final ProductMapper productMapper;

    public ProductService(PagedResponseFactory pagedResponseFactory, ProductMapper productMapper) {
        this.pagedResponseFactory = pagedResponseFactory;
        this.productMapper = productMapper;
    }

    public PagedResponse<ProductResponse> getAll(int page, int size) {
        PanacheQuery<Product> query = Product.findAll().page(page, size);

        return pagedResponseFactory.create(query, productMapper::toResponse);
    }

    public ProductResponse getById(UUID id) {
        Product product = Product.findById(id);

        if (product == null)
            throw new NotFoundException("Product not found by ID: " + id);

        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse create(CreateProductRequest createProductRequest) {
        Product product = productMapper.toEntity(createProductRequest);
        product.persist();

        return productMapper.toResponse(product);
    }

    public void deleteById(UUID id) {
        Product product = Product.findById(id);
        if (product == null)
            throw new NotFoundException("Product not found by ID: " + id);
        product.delete();
    }

    public ProductResponse updateById(UUID id, UpdateProductRequest request) {
        Product product = Product.findById(id);

        if (product == null)
            throw new NotFoundException("Product not found by ID: " + id);

        if (request.name().isPresent())
            product.name = request.name().get();
        if (request.description().isPresent())
            product.description = request.description().get();
        if (request.price().isPresent())
            product.price = request.price().get();

        product.persist();

        return productMapper.toResponse(product);
    }
}
