package com.quarkus.application.mapper;

import com.quarkus.application.dto.CreateProductRequest;
import com.quarkus.application.dto.ProductResponse;
import com.quarkus.domain.Product;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductMapper {
    public ProductResponse toResponse(Product entity){
        return new ProductResponse(
                entity.id,
                entity.name,
                entity.description,
                entity.price
        );
    }

    public Product toEntity(CreateProductRequest request) {
        Product product = new Product();
        product.name = request.name();

        if (request.description().isPresent())
            product.description = request.description().get();

        product.price = request.price();

        return product;
    }
}
