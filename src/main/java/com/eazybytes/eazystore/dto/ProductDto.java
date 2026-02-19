package com.eazybytes.eazystore.dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class ProductDto {

    private Long productId;
    private String name;
    private String description;
    private Integer Popularity;
    private BigDecimal price;
    private String imageUrl;
    private Instant createdAt;
}
