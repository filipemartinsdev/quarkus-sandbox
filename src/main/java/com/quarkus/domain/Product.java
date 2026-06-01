package com.quarkus.domain;

import com.pgvector.PGvector;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

@Entity @Table(name = "product")
public class Product extends PanacheEntityBase {
    @Id @GeneratedValue
    public UUID id;

    @NotEmpty
    public String name;

    public String description;

    @NotNull @Min(0)
    public BigDecimal price;
}
