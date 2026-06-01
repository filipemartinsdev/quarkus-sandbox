package com.quarkus.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Optional;

public record CreateProductRequest(
        @NotEmpty String name,
        Optional<@NotEmpty String> description,
        @NotNull @Min(0) BigDecimal price
) {
}
