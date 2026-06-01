package com.quarkus.application.dto;

import java.math.BigDecimal;
import java.util.Optional;

public record UpdateProductRequest(
        Optional<String> name,
        Optional<String> description,
        Optional<BigDecimal> price
) {
}
